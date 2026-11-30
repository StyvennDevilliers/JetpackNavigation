package com.example.jetpacknavigation.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.jetpacknavigation.R
import com.example.jetpacknavigation.databinding.FragmentHomeBinding
import com.example.jetpacknavigation.models.DataForBinding
import com.example.jetpacknavigation.models.DataForBindingViewModel


class Fragment_Home : Fragment(R.layout.fragment_home) {
    private lateinit var binding: FragmentHomeBinding
    lateinit var dataForBindingViewModel : DataForBindingViewModel


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding = FragmentHomeBinding.bind(view)
        dataForBindingViewModel = ViewModelProvider(requireActivity()).get(DataForBindingViewModel::class.java)

        binding.lifecycleOwner = viewLifecycleOwner
        binding.infoConnexion = dataForBindingViewModel

        binding.editTextEmailAddress.setText(dataForBindingViewModel.emailInput.value.orEmpty())

        binding.buttonConnexion.setOnClickListener {

            val email = binding.editTextEmailAddress.text.toString().lowercase()
            var motdepasse = binding.editTextMotDePasse.text.toString()

            when {
                email.isEmpty() -> {
                    binding.editTextEmailAddress.setError(getString(R.string.mailEmpty))
                    Toast.makeText(context, getString(R.string.mailEmpty), Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }
                motdepasse.isEmpty() -> {
                    binding.editTextMotDePasse.setError(getString(R.string.mdpEmpty))
                    Toast.makeText(context, getString(R.string.mdpEmpty), Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }
                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    binding.editTextEmailAddress.setError(getString(R.string.mailNonConforme))
                    Toast.makeText(context, getString(R.string.mailNonConforme), Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }
            }

            val connection = dataForBindingViewModel.connections.firstOrNull {
                email == it.emailAddress && motdepasse == it.password
            }
            if (connection != null) {
                Toast.makeText(context, getString(R.string.identification_Valide), Toast.LENGTH_LONG).show()
                dataForBindingViewModel.updateDataForBinding(DataForBinding(email, motdepasse, connection.nom))
                findNavController().navigate(R.id.action_fragment_Home_to_fragment_Connected)
            }
            else {
                Toast.makeText(context,getString(R.string.identification_Non_Valide), Toast.LENGTH_LONG).show()
            }


        }
    }

    override fun onResume() {
        binding.editTextEmailAddress.setText(dataForBindingViewModel.emailInput.value.orEmpty())

        super.onResume()
    }
}