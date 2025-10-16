package com.example.androidcalculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Rafa R.G.
class MainActivity : AppCompatActivity() {

    // Declaramos las variables para los elementos de la interfaz de usuario (UI).
    // 'lateinit' significa que las inicializaremos más tarde.
    private lateinit var editTextNumber1: EditText // Campo para el primer número
    private lateinit var editTextNumber2: EditText // Campo para el segundo número
    private lateinit var editTextResult: EditText // Campo para mostrar el resultado
    private lateinit var editTextRemainder: EditText // Campo para mostrar el resto de la división
    private lateinit var textViewResult2: TextView // Etiqueta para el campo del resto

    // Esta función se llama cuando se crea la actividad por primera vez.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Habilita el modo de borde a borde para la pantalla.
        setContentView(R.layout.activity_main) // Vincula esta clase con su archivo de diseño XML.

        // Ajusta los paddings de la vista para evitar que el contenido se superponga con las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inicializamos las variables de la UI, conectándolas con los elementos del layout XML a través de su ID.
        editTextNumber1 = findViewById(R.id.editTextNumber1)
        editTextNumber2 = findViewById(R.id.editTextNumber2)
        editTextResult = findViewById(R.id.editTextResult)
        editTextRemainder = findViewById(R.id.editTextRemainder)
        textViewResult2 = findViewById(R.id.textViewResult2)

        // Hacemos lo mismo para los botones.
        val buttonAdd = findViewById<Button>(R.id.buttonAdd)
        val buttonSubstract = findViewById<Button>(R.id.buttonSubstract)
        val buttonMultiply = findViewById<Button>(R.id.buttonMultiply)
        val buttonDivide = findViewById<Button>(R.id.buttonDivide)

        // Hacemos que los campos de resultado y resto no se puedan modificar por el usuario.
        editTextResult.isFocusable = false
        editTextResult.isClickable = false
        editTextRemainder.isFocusable = false
        editTextRemainder.isClickable = false

        // Ocultamos el campo del resto y su etiqueta por defecto, solo se mostrarán al dividir.
        editTextRemainder.visibility = View.GONE
        textViewResult2.visibility = View.GONE

        // Configuramos lo que sucede cuando se hace clic en el botón de sumar.
        buttonAdd.setOnClickListener {
            // Llamamos a nuestra función genérica para realizar la operación de suma.
            performOperation { num1, num2 -> num1 + num2 }
        }

        // Configuramos el clic para el botón de restar.
        buttonSubstract.setOnClickListener {
            performOperation { num1, num2 -> num1 - num2 }
        }

        // Configuramos el clic para el botón de multiplicar.
        buttonMultiply.setOnClickListener {
            performOperation { num1, num2 -> num1 * num2 }
        }

        // Configuramos el clic para el botón de dividir, que tiene una lógica especial.
        buttonDivide.setOnClickListener {
            // Primero, validamos que los campos de entrada no estén vacíos.
            if (validateInputs()) {
                // Convertimos el texto de los EditText a números enteros.
                val num1 = editTextNumber1.text.toString().toInt()
                val num2 = editTextNumber2.text.toString().toInt()

                // Comprobamos que el segundo número no sea cero para evitar un error en la división.
                if (num2 == 0) {
                    // Si es cero, mostramos un mensaje de advertencia.
                    Toast.makeText(this, "El segundo número no puede ser 0 al dividir", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener // Salimos de la función de clic.
                }

                // Realizamos la división entera y calculamos el resto.
                val result = num1 / num2
                val remainder = num1 % num2

                // Mostramos el resultado y el resto en sus campos correspondientes.
                editTextResult.setText(result.toString())
                editTextRemainder.setText(remainder.toString())
                
                // Hacemos visibles el campo del resto y su etiqueta.
                editTextRemainder.visibility = View.VISIBLE
                textViewResult2.visibility = View.VISIBLE
            }
        }
    }

    // Esta función comprueba si los campos de texto de los números están vacíos.
    private fun validateInputs(): Boolean {
        if (editTextNumber1.text.toString().isEmpty() || editTextNumber2.text.toString().isEmpty()) {
            // Si alguno está vacío, muestra un mensaje Toast.
            Toast.makeText(this, "Los campos no pueden quedar vacíos", Toast.LENGTH_SHORT).show()
            return false // Devuelve 'false' porque la validación ha fallado.
        }
        return true // Devuelve 'true' si ambos campos tienen contenido.
    }

    // Esta es una función genérica para realizar las operaciones de sumar, restar y multiplicar.
    // Acepta una 'operación' como parámetro, que es una función que toma dos enteros y devuelve un entero.
    private fun performOperation(operation: (Int, Int) -> Int) {
        // Validamos las entradas primero.
        if (validateInputs()) {
            val num1 = editTextNumber1.text.toString().toInt()
            val num2 = editTextNumber2.text.toString().toInt()
            
            // Ejecutamos la operación que nos han pasado como parámetro (suma, resta, etc.).
            val result = operation(num1, num2)
            
            // Mostramos el resultado.
            editTextResult.setText(result.toString())

            // Ocultamos los campos del resto, ya que solo son para la división.
            editTextRemainder.visibility = View.GONE
            textViewResult2.visibility = View.GONE
            editTextRemainder.text.clear() // Limpiamos el campo del resto.
        }
    }
}
