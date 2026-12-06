package com.example.gestorbaos.ui.theme.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gestorbaos.model.Componente
import com.example.gestorbaos.model.Receta
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

data class AdicionResultado(
    val nombre: String,
    val concentracion: String,
    val cantidad: Double,
    val unidad: String,
    val esMano: Boolean,
    val esAgua: Boolean = false
)

@SuppressLint("DefaultLocale")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AjusteScreen(
    recetas: List<Receta>,
    recetaInicialId: Int? = null,
    onAjusteCalculado: (Receta, Receta) -> Unit = { _, _ -> }
) {
    var desplegableActualAbierto by remember { mutableStateOf(false) }

    var recetaActualSeleccionada by remember(recetaInicialId, recetas) {
        mutableStateOf(
            if (recetaInicialId != null) recetas.find { it.codigo == recetaInicialId } else null
        )
    }
    var litrosActualTexto by remember { mutableStateOf("100") }

    var desplegableObjetivoAbierto by remember { mutableStateOf(false) }

    val recetasMismaMaquina = remember(recetaActualSeleccionada, recetas) {
        if (recetaActualSeleccionada != null) {
            recetas.filter { it.maquina == recetaActualSeleccionada?.maquina }
        } else {
            emptyList()
        }
    }

    var recetaObjetivoSeleccionada by remember { mutableStateOf<Receta?>(null) }
    var litrosObjetivoTexto by remember { mutableStateOf("2000") }

    var listaResultados by remember { mutableStateOf<List<AdicionResultado>?>(null) }
    var litrosTanqueCalculado by remember { mutableDoubleStateOf(2000.0) }

    LaunchedEffect(recetaActualSeleccionada) {
        if (recetaObjetivoSeleccionada != null && recetaObjetivoSeleccionada?.maquina != recetaActualSeleccionada?.maquina) {
            recetaObjetivoSeleccionada = null
            listaResultados = null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // ---------------- RECETA ACTUAL ----------------
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "1. ACTUAL",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )

                ExposedDropdownMenuBox(
                    expanded = desplegableActualAbierto,
                    onExpandedChange = { desplegableActualAbierto = !desplegableActualAbierto }
                ) {
                    OutlinedTextField(
                        value = recetaActualSeleccionada?.let { "${it.codigo} - ${it.nombre} (${it.maquina})" } ?: "Seleccionar receta actual",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = desplegableActualAbierto) },
                        modifier = Modifier
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = desplegableActualAbierto,
                        onDismissRequest = { desplegableActualAbierto = false }
                    ) {
                        recetas.forEach { receta ->
                            DropdownMenuItem(
                                text = { Text("${receta.codigo} - ${receta.nombre} (${receta.maquina})") },
                                onClick = {
                                    recetaActualSeleccionada = receta
                                    desplegableActualAbierto = false
                                }
                            )
                        }
                    }
                }

                recetaActualSeleccionada?.let { receta ->
                    val volActual = litrosActualTexto.toDoubleOrNull() ?: 0.0

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                            .padding(8.dp)
                    ) {
                        receta.componentes.forEach { comp ->
                            val conc = extraerValorNumerico(comp.cant)
                            val esGramos = comp.cant.contains("g/l", ignoreCase = true)
                            val totalPresente = (volActual * conc) / 1000.0
                            val unidadText = if (esGramos) "g" else "L"
                            val cantidadMostrada = if (esGramos) totalPresente * 1000 else totalPresente

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("${comp.nombre} (${comp.cant})", style = MaterialTheme.typography.bodySmall)
                                Text(
                                    text = "Total: ${formatearCantidad(cantidadMostrada)} $unidadText",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = litrosActualTexto,
                    onValueChange = { litrosActualTexto = filtrarDecimal(it) },
                    label = { Text("Litros Actuales (L)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
            }
        }

        // ---------------- RECETA OBJETIVO ----------------
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "2. OBJETIVO",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )

                ExposedDropdownMenuBox(
                    expanded = desplegableObjetivoAbierto,
                    onExpandedChange = {
                        if (recetaActualSeleccionada != null) {
                            desplegableObjetivoAbierto = !desplegableObjetivoAbierto
                        }
                    }
                ) {
                    OutlinedTextField(
                        value = recetaObjetivoSeleccionada?.let { "${it.codigo} - ${it.nombre}" }
                            ?: if (recetaActualSeleccionada == null) "Elige primero la receta actual" else "Seleccionar receta objetivo",
                        onValueChange = {},
                        readOnly = true,
                        enabled = recetaActualSeleccionada != null,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = desplegableObjetivoAbierto) },
                        modifier = Modifier
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = desplegableObjetivoAbierto,
                        onDismissRequest = { desplegableObjetivoAbierto = false }
                    ) {
                        recetasMismaMaquina.forEach { receta ->
                            DropdownMenuItem(
                                text = { Text("${receta.codigo} - ${receta.nombre}") },
                                onClick = {
                                    recetaObjetivoSeleccionada = receta
                                    desplegableObjetivoAbierto = false
                                }
                            )
                        }
                    }
                }

                recetaObjetivoSeleccionada?.let { receta ->
                    val volObj = litrosObjetivoTexto.toDoubleOrNull() ?: 0.0

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                            .padding(8.dp)
                    ) {
                        receta.componentes.forEach { comp ->
                            val conc = extraerValorNumerico(comp.cant)
                            val esGramos = comp.cant.contains("g/l", ignoreCase = true)
                            val totalNecesario = (volObj * conc) / 1000.0
                            val unidadText = if (esGramos) "Kg" else "L"

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("${comp.nombre} (${comp.cant})", style = MaterialTheme.typography.bodySmall)
                                Text(
                                    text = "Total: ${formatearCantidad(totalNecesario)} $unidadText",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = litrosObjetivoTexto,
                    onValueChange = { litrosObjetivoTexto = filtrarDecimal(it) },
                    label = { Text("Litros Objetivo (L)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
            }
        }

        // ---------------- BOTÓN CALCULAR ----------------
        Button(
            onClick = {
                val volActual = litrosActualTexto.toDoubleOrNull() ?: 0.0
                val volObjetivo = litrosObjetivoTexto.toDoubleOrNull() ?: 0.0

                if (recetaActualSeleccionada != null && recetaObjetivoSeleccionada != null && volObjetivo > 0) {
                    litrosTanqueCalculado = volObjetivo
                    listaResultados = calcularAjuste(
                        recetaActual = recetaActualSeleccionada!!,
                        volumenActual = volActual,
                        recetaObjetivo = recetaObjetivoSeleccionada!!,
                        volumenObjetivo = volObjetivo
                    )
                    onAjusteCalculado(recetaActualSeleccionada!!, recetaObjetivoSeleccionada!!)
                }
            },
            enabled = recetaActualSeleccionada != null && recetaObjetivoSeleccionada != null,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Icon(Icons.Default.Calculate, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("CALCULAR AJUSTE DE BAÑO", fontWeight = FontWeight.Bold)
        }

        // ---------------- RESULTADO DEL AJUSTE ----------------
        listaResultados?.let { resultados ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "PREPARACIÓN ORDENADOR",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Tanque Ajuste\n${formatearLitrosTanque(litrosTanqueCalculado)} L",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    HorizontalDivider()

                    resultados.forEach { adicion ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = if (adicion.esMano) "✋ " else "🔷 ",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Column {
                                    Text(
                                        text = adicion.nombre,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    if (adicion.concentracion.isNotBlank()) {
                                        Text(
                                            text = "Conc: ${adicion.concentracion}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

                            Text(
                                text = "${formatearCantidad(adicion.cantidad)} ${adicion.unidad}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

// ---------------- FUNCIONES DE FORMATO Y CÁLCULO ----------------

private fun formatearCantidad(valor: Double): String {
    return String.format(Locale.US, "%.3f", valor)
}

private fun formatearLitrosTanque(valor: Double): String {
    val symbols = DecimalFormatSymbols(Locale.US)
    return DecimalFormat("0.###", symbols).format(valor)
}

private fun filtrarDecimal(texto: String): String {
    val normalizado = texto.replace(',', '.')
    var puntoUsado = false
    return buildString {
        for (c in normalizado) {
            if (c.isDigit()) {
                append(c)
            } else if (c == '.' && !puntoUsado) {
                append(c)
                puntoUsado = true
            }
        }
    }
}

private fun extraerValorNumerico(texto: String): Double {
    val limpio = texto.replace("cc/l", "", ignoreCase = true)
        .replace("g/l", "", ignoreCase = true)
        .trim()
        .replace(",", ".")
    return limpio.toDoubleOrNull() ?: 0.0
}

private fun calcularAjuste(
    recetaActual: Receta,
    volumenActual: Double,
    recetaObjetivo: Receta,
    volumenObjetivo: Double
): List<AdicionResultado> {
    val resultados = mutableListOf<AdicionResultado>()
    var acumuladoLitrosQuimicos = 0.0

    recetaObjetivo.componentes.forEach { compObj ->
        val concObj = extraerValorNumerico(compObj.cant)
        val esGramos = compObj.cant.contains("g/l", ignoreCase = true)
        val esMano = compObj.mano.equals("true", ignoreCase = true)

        val compAct = recetaActual.componentes.find { it.nombre.equals(compObj.nombre, ignoreCase = true) }
        val concAct = compAct?.let { extraerValorNumerico(it.cant) } ?: 0.0

        val necesidadTotal = (volumenObjetivo * concObj) / 1000.0
        val presenteActual = (volumenActual * concAct) / 1000.0
        val cantidadAnadir = (necesidadTotal - presenteActual).coerceAtLeast(0.0)

        val unidad = if (esGramos) "Kg" else "L"

        if (!esGramos) {
            acumuladoLitrosQuimicos += cantidadAnadir
        }

        resultados.add(
            AdicionResultado(
                nombre = compObj.nombre,
                concentracion = compObj.cant,
                cantidad = cantidadAnadir,
                unidad = unidad,
                esMano = esMano
            )
        )
    }

    val aguaNecesaria = ((volumenObjetivo - volumenActual) - acumuladoLitrosQuimicos).coerceAtLeast(0.0)

    resultados.add(
        0,
        AdicionResultado(
            nombre = "AGUA",
            concentracion = "",
            cantidad = aguaNecesaria,
            unidad = "L",
            esMano = false,
            esAgua = true
        )
    )

    return resultados
}

@Preview(showBackground = true)
@Composable
fun AjusteScreenPreview() {
    val mockRecetas = listOf(
        Receta(
            codigo = 68,
            nombre = "IMPREG. ALGODON 100%",
            maquina = "OSTHOFF",
            componentes = listOf(
                Componente("SOSA CÁUSTICA", "40 cc/l", "false"),
                Componente("FELOSAN FOX", "8 cc/l", "false"),
                Componente("CONTAVAN ICE", "5 cc/l", "false"),
                Componente("AGUA OXIGENADA 50%", "50 cc/l", "false"),
                Componente("PERSULFATO SÓDICO", "5 g/l", "true")
            )
        ),
        Receta(
            codigo = 27944,
            nombre = "IMPREG. ALGODÓN DIFÍCIL",
            maquina = "OSTHOFF",
            componentes = listOf(
                Componente("SOSA CÁUSTICA", "40 cc/l", "false"),
                Componente("TANNEX HC-BS", "4 cc/l", "true"),
                Componente("TANADYE BOOSTER", "6 cc/l", "true"),
                Componente("TANATERGE ADVANCE", "4 cc/l", "true"),
                Componente("AGUA OXIGENADA 50%", "50 cc/l", "false"),
                Componente("PERSULFATO SÓDICO", "5 g/l", "true")
            )
        )
    )

    MaterialTheme {
        AjusteScreen(
            recetas = mockRecetas
        )
    }
}