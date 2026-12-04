package com.example.kotlinpetmanager.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kotlinpetmanager.data.model.Paciente
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

/**
 * Estado que representa los valores y mensajes del formulario de registro de pacientes.
 */
data class FormUiState(
    val nombre: String = "",
    val especie: String = "",
    val edad: String = "",
    val contactoEmergencia: String = "",
    val esUrgencia: Boolean = false,
    val mensaje: String = "",
    val esError: Boolean = false
)

/**
 * ViewModel que administra el estado de los pacientes y la lógica del formulario.
 */
class PacienteViewModel : ViewModel() {

    // Lista privada de pacientes (private set)
    private val _pacientes = MutableStateFlow<List<Paciente>>(
        listOf(
            Paciente(
                id = UUID.randomUUID().toString(),
                nombre = "Firulais",
                especie = "Canino / Labrador",
                edad = 3,
                contactoEmergencia = "3001234567",
                esUrgencia = true
            ),
            Paciente(
                id = UUID.randomUUID().toString(),
                nombre = "Michi",
                especie = "Felino / Siames",
                edad = 2,
                contactoEmergencia = "3119876543",
                esUrgencia = false
            )
        )
    )

    // Lista observable para la interfaz
    val pacientes: StateFlow<List<Paciente>> = _pacientes.asStateFlow()

    // Estado observable del formulario
    private val _formState = MutableStateFlow(FormUiState())
    val formState: StateFlow<FormUiState> = _formState.asStateFlow()

    // Metodos para actualizar el estado del formulario
    fun onNombreChange(nuevoNombre: String) {
        _formState.value = _formState.value.copy(nombre = nuevoNombre, mensaje = "")
    }

    fun onEspecieChange(nuevaEspecie: String) {
        _formState.value = _formState.value.copy(especie = nuevaEspecie, mensaje = "")
    }

    fun onEdadChange(nuevaEdad: String) {
        if (nuevaEdad.all { it.isDigit() }) {
            _formState.value = _formState.value.copy(edad = nuevaEdad, mensaje = "")
        }
    }

    fun onContactoChange(nuevoContacto: String) {
        _formState.value = _formState.value.copy(contactoEmergencia = nuevoContacto, mensaje = "")
    }

    fun onUrgenciaChange(nuevaUrgencia: Boolean) {
        _formState.value = _formState.value.copy(esUrgencia = nuevaUrgencia, mensaje = "")
    }

    /**
     * Agrega un paciente utilizando el estado actual del formulario.
     */
    fun agregarPaciente(): Boolean {
        val state = _formState.value

        if (state.nombre.isBlank() || state.especie.isBlank() || state.edad.isBlank() || state.contactoEmergencia.isBlank()) {
            _formState.value = state.copy(
                mensaje = "Por favor completa todos los campos del formulario.",
                esError = true
            )
            return false
        }

        val edadNumerica = state.edad.toIntOrNull()
        if (edadNumerica == null || edadNumerica < 0 || edadNumerica > 100) {
            _formState.value = state.copy(
                mensaje = "Ingresa una edad válida en años (entre 0 y 100).",
                esError = true
            )
            return false
        }

        val nuevoPaciente = Paciente(
            id = UUID.randomUUID().toString(),
            nombre = state.nombre.trim(),
            especie = state.especie.trim(),
            edad = edadNumerica,
            contactoEmergencia = state.contactoEmergencia.trim(),
            esUrgencia = state.esUrgencia
        )

        _pacientes.value = listOf(nuevoPaciente) + _pacientes.value
        limpiarFormulario()
        _formState.value = _formState.value.copy(
            mensaje = "¡Paciente '${nuevoPaciente.nombre}' registrado con éxito!",
            esError = false
        )
        return true
    }

    /**
     * Sobrecarga de agregarPaciente con parámetros explícitos.
     */
    fun agregarPaciente(
        nombre: String,
        especie: String,
        edad: String,
        contactoEmergencia: String,
        esUrgencia: Boolean
    ): Boolean {
        if (nombre.isBlank() || especie.isBlank() || edad.isBlank() || contactoEmergencia.isBlank()) {
            return false
        }
        val edadNumerica = edad.toIntOrNull() ?: return false
        if (edadNumerica < 0) return false

        val nuevoPaciente = Paciente(
            id = UUID.randomUUID().toString(),
            nombre = nombre.trim(),
            especie = especie.trim(),
            edad = edadNumerica,
            contactoEmergencia = contactoEmergencia.trim(),
            esUrgencia = esUrgencia
        )
        _pacientes.value = listOf(nuevoPaciente) + _pacientes.value
        return true
    }

    /**
     * Limpia y resetea los campos del formulario.
     */
    fun limpiarFormulario() {
        _formState.value = FormUiState()
    }

    /**
     * Elimina un paciente registrado por su ID.
     */
    fun eliminarPaciente(id: String) {
        _pacientes.value = _pacientes.value.filterNot { it.id == id }
    }
}
