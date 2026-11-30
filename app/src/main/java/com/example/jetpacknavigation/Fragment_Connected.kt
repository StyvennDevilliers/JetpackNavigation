package com.example.jetpacknavigation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.jetpacknavigation.databinding.FragmentConnectedBinding
import com.example.jetpacknavigation.models.DataForBindingViewModel


class Fragment_Connected : Fragment(R.layout.fragment_connected) {
   private lateinit var binding : FragmentConnectedBinding
   lateinit var viewModelPartage : DataForBindingViewModel

   override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
      binding = FragmentConnectedBinding.bind(view)
      binding.lifecycleOwner = viewLifecycleOwner
      viewModelPartage = ViewModelProvider(requireActivity()).get(DataForBindingViewModel::class.java)
      binding.infoConnexion = viewModelPartage

      binding.buttonRetour.setOnClickListener {
         findNavController().navigate(R.id.action_fragment_Connected_to_fragment_Home)
      }
   }
}