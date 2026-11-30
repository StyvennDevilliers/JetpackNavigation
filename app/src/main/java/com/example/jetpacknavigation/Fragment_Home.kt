package com.example.jetpacknavigation

import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.jetpacknavigation.databinding.FragmentHomeBinding
import com.example.jetpacknavigation.models.DataForBinding
import com.example.jetpacknavigation.models.DataForBindingViewModel


class Fragment_Home : Fragment(R.layout.fragment_home) {
    private lateinit var binding: FragmentHomeBinding

    lateinit var dataForBindingViewModel : DataForBindingViewModel


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding = FragmentHomeBinding.bind(view)
        dataForBindingViewModel = ViewModelProvider(requireActivity()).get(DataForBindingViewModel::class.java)

        binding.infoConnexion = dataForBindingViewModel
        binding.buttonConnexion.setOnClickListener {

            var email = binding.editTextEmailAddress.text.toString().lowercase()
            var motdepasse = binding.editTextMotDePasse.text.toString()
            var mailvide = TextUtils.isEmpty(email)
            if(mailvide){
                binding.editTextEmailAddress.setError(getString(R.string.mailEmpty))
                Toast.makeText(context,getString(R.string.mailEmpty), Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            var motdepassevide = TextUtils.isEmpty(motdepasse)
            if(motdepassevide){
                binding.editTextMotDePasse.setError(getString(R.string.mdpEmpty))
                Toast.makeText(context,getString(R.string.mdpEmpty), Toast.LENGTH_LONG).show()

                return@setOnClickListener
            }
            var isMailValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()
            if(!isMailValid) {
                binding.editTextEmailAddress.setError(getString(R.string.mailNonConforme))
                Toast.makeText(context,getString(R.string.mailNonConforme), Toast.LENGTH_LONG).show()

                return@setOnClickListener
            }
            dataForBindingViewModel.connections.forEach { connection ->
                if(email != connection.emailAddress) return@forEach
                if(motdepasse != connection.password) return@forEach
                dataForBindingViewModel.updateDataForBinding(DataForBinding(email,motdepasse, connection.nom ))
                findNavController().navigate(R.id.action_fragment_Home_to_fragment_Connected)
            }

        }
    }
}