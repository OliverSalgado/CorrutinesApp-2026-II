package com.example.corrutinesapp_2026_ii.MainViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    var contador1 by mutableStateOf(0)
        private set

    var contador2 by mutableStateOf(0)
        private set

    var estado by mutableStateOf("Sin iniciar")
        private set

    var isRunning by mutableStateOf(false)
        private set

    private var procesoJob: Job? = null

    fun iniciarProceso() {
        if (isRunning) return

        procesoJob = viewModelScope.launch {
            try {
                reiniciarEstados()
                isRunning = true

                estado = "Ejecutando contador 1..."
                ejecutarContador(
                    total = 10,
                    onTick = { valor -> contador1 = valor }
                )

                estado = "Ejecutando contador 2..."
                ejecutarContador(
                    total = 10,
                    onTick = { valor -> contador2 = valor }
                )

                estado = "Proceso terminado"
            } catch (e: CancellationException) {
                estado = "Proceso cancelado"
            } finally {
                isRunning = false
                procesoJob = null
            }
        }
    }

    fun cancelarProceso() {
        procesoJob?.cancel()
    }

    private fun reiniciarEstados() {
        contador1 = 0
        contador2 = 0
        estado = "Iniciando..."
    }

    // Función suspend principal del contador
    private suspend fun ejecutarContador(
        total: Int,
        onTick: (Int) -> Unit
    ) {
        for (i in 1..total) {
            realizarTick(i, onTick)
        }
    }

    // Subrutina suspend anidada
    private suspend fun realizarTick(
        valor: Int,
        onTick: (Int) -> Unit
    ) {
        esperarUnSegundo()
        verificarCancelacion()
        actualizarContador(valor, onTick)
    }

    // Subrutinas suspend adicionales
    private suspend fun esperarUnSegundo() {
        delay(1000)
    }

    private suspend fun verificarCancelacion() {
        currentCoroutineContext().ensureActive()
    }

    private suspend fun actualizarContador(
        valor: Int,
        onTick: (Int) -> Unit
    ) {
        onTick(valor)
    }
}