package cl.unab.mvvm

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import cl.unab.mvvm.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: ContadorViewModel by viewModels()
    private val personaViewModel: PersonaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        //binding del view
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)



        //Ejemplo con Objeto
        // Observador
        personaViewModel.persona.observe(this, Observer {
                persona ->
            binding.textView.text = "Nombre: ${persona.nombre} Edad: ${persona.edad}"
        })

        binding.personabtn.setOnClickListener {
            personaViewModel.actualizarPersona("Andres",50)
        }

        //Ejemplo con variable
        // Enteractuador con la data en ViewModel
        binding.button.setOnClickListener {
            viewModel.increment()
        }


        // Observador
        viewModel.counter.observe(this, Observer {
                contador ->
            binding.textView.text = "Contador: $contador"
        })


    }
}