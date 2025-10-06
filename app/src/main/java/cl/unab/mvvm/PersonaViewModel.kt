package cl.unab.mvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class PersonaViewModel: ViewModel() {

    //MUTABLE = EDITABLE
    private val _persona = MutableLiveData(
        Persona("Sin nombre", 0)
    )

    //variable publica de SOLO LECTURA (LiveData)
    val persona: LiveData<Persona> = _persona

    fun actualizarPersona(nombre: String, edad: Int) {
        _persona.value = Persona(nombre, edad)
    }

    fun setPersonaNombre(nombre: String){
        _persona.value?.nombre = nombre
    }



}