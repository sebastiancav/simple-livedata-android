package cl.unab.mvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ContadorViewModel: ViewModel() {
    val counter = MutableLiveData(0)
    fun increment() {
        counter.value = counter.value?.plus(1)
    }
}