package com.example.jetpacknavigation.models

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class DataForBindingViewModel: ViewModel() {
    private val _dataForBinding = MutableLiveData<DataForBinding>()

    val dataForBinding: LiveData<DataForBinding> = _dataForBinding
    val connections = arrayListOf(
        DataForBinding("mail1@gmail.com", "mail1", "nom1"),
        DataForBinding("mail2@gmail.com", "mail2","nom2"),
        DataForBinding("mail3@gmail.com", "mail3","nom3"),
        DataForBinding("m@m.com", "m","momm")
    )

    init {

        _dataForBinding.value = DataForBinding()
    }
    fun updateDataForBinding(data: DataForBinding) {
        _dataForBinding.value = data
    }

    fun actualDataForBinding(): DataForBinding {
        return _dataForBinding.value ?: DataForBinding()

    }
}