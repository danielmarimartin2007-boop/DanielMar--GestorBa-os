package com.example.gestorbaos.viewmodel

import androidx.lifecycle.ViewModel
import com.example.gestorbaos.model.Componente
import com.example.gestorbaos.model.Receta
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.gestorbaos.ui.theme.screen.RegistroHistorial
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class RecetasViewModel : ViewModel() {

    private val _listaRecetas = MutableStateFlow(
        value = listOf(
            Receta(
                codigo = 15,
                nombre = "TOB ALGODON",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "TUBINGAL RNJ", cant = "18 cc/l", mano = "false"),
                    Componente(nombre = "ÁCIDO ACÉTICO 80%", cant = "3 cc/l", mano = "false"),
                    Componente(nombre = "AUXICOL", cant = "0,7 cc/l", mano = "true")
                )
            ),
            Receta(
                codigo = 67,
                nombre = "BLANQUEO+MERCERIZADO",
                maquina = "BRUGMAN 1",
                componentes = listOf(
                    Componente(nombre = "SOSA CÁUSTICA", cant = "30 cc/l", mano = "false"),
                    Componente(nombre = "TANACID UNA", cant = "30 cc/l", mano = "false"),
                    Componente(nombre = "FELOSAN FOX", cant = "19 cc/l", mano = "false"),
                    Componente(nombre = "AGUA OXIGENADA 50%", cant = "45 cc/l", mano = "false")
                )
            ),
            Receta(
                codigo = 27944,
                nombre = "IMPREG. ALGODÓN DIFÍCIL",
                maquina = "OSTHOFF",
                componentes = listOf(
                    Componente(nombre = "SOSA CÁUSTICA", cant = "40 cc/l", mano = "true"),
                    Componente(nombre = "TANNEX HC-BS", cant = "4 cc/l", mano = "true"),
                    Componente(nombre = "TANADYE BOOSTER", cant = "6 cc/l", mano = "true"),
                    Componente(nombre = "AGUA OXIGENADA 50%", cant = "50 cc/l", mano = "false"),
                    Componente(nombre = "PERSULFATO SÓDICO", cant = "5 g/l", mano = "true")
                )
            ),
            Receta(
                codigo = 19,
                nombre = "T.P ALGODÓN 100%",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "ÁCIDO ACÉTICO 80%", cant = "2 cc/l", mano = "false"),
                    Componente(nombre = "TUBINGAL RNJ", cant = "40 cc/l", mano = "false"),
                    Componente(nombre = "AUXICOL JET", cant = "0,7 cc/l", mano = "true")
                )
            ),
            Receta(
                codigo = 68,
                nombre = "OSTHOFF IMPREG. ALGODON 100%",
                maquina = "OSTHOFF",
                componentes = listOf(
                    Componente(nombre = "SOSA CÁUSTICA", cant = "40 cc/l", mano = "false"),
                    Componente(nombre = "FELOSAN FOX", cant = "8 cc/l", mano = "false"),
                    Componente(nombre = "CONTAVAN ICE", cant = "5 cc/l", mano = "false"),
                    Componente(nombre = "AGUA OXIGENADA 50%", cant = "50 cc/l", mano = "false"),
                    Componente(nombre = "PERSULFATO SÓDICO", cant = "5 g/l", mano = "true"),
                    Componente(nombre = "SUBITOL NSN", cant = "1 cc/l", mano = "true")
                )
            ),
            Receta(
                codigo = 70,
                nombre = "OSTHOFF IMPREG. MEZCLAS",
                maquina = "OSTHOFF",
                componentes = listOf(
                    Componente(nombre = "SOSA CÁUSTICA", cant = "25 cc/l", mano = "false"),
                    Componente(nombre = "FELOSAN FOX", cant = "6 cc/l", mano = "false"),
                    Componente(nombre = "CONTAVAN ICE", cant = "2,8 cc/l", mano = "false"),
                    Componente(nombre = "AGUA OXIGENADA 50%", cant = "28 cc/l", mano = "false"),
                    Componente(nombre = "SUBITOL NSN", cant = "1 cc/l", mano = "true")
                )
            ),
            Receta(
                codigo = 89,
                nombre = "LAVADO IMPREGNACION",
                maquina = "BRUGMAN 1",
                componentes = listOf(
                    Componente(nombre = "FELOSAN FOX", cant = "15 cc/l", mano = "false"),
                    Componente(nombre = "SOSA CÁUSTICA", cant = "8 cc/l", mano = "false"),
                    Componente(nombre = "TANACID UNA", cant = "12 cc/l", mano = "false")
                )
            ),
            Receta(
                codigo = 93,
                nombre = "LAVADO ANTES TINTURA",
                maquina = "BRUGMAN 1",
                componentes = listOf(
                    Componente(nombre = "TANACID UNA", cant = "5,85 cc/l", mano = "false")
                )
            ),
            Receta(
                codigo = 13552,
                nombre = "SANFOR TOB NUEVO",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "TUBINGAL RNJ", cant = "8 cc/l", mano = "false"),
                    Componente(nombre = "ÁCIDO ACÉTICO 80%", cant = "4 cc/l", mano = "false"),
                    Componente(nombre = "AUXICOL JET", cant = "0,7 cc/l", mano = "true")
                )
            ),
            Receta(
                codigo = 14120,
                nombre = "LAVADO+MERCERIZADO",
                maquina = "BRUGMAN 1",
                componentes = listOf(
                    Componente(nombre = "FELOSAN FOX", cant = "15 cc/l", mano = "false"),
                    Componente(nombre = "SOSA CÁUSTICA", cant = "10 cc/l", mano = "false"),
                    Componente(nombre = "TANACID UNA", cant = "24 cc/l", mano = "false")
                )
            ),
            Receta(
                codigo = 14835,
                nombre = "SANFOR INDIGO LAVADO",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "ÁCIDO ACÉTICO 80%", cant = "4 cc/l", mano = "false"),
                    Componente(nombre = "TUBINGAL RNJ", cant = "20 cc/l", mano = "false"),
                    Componente(nombre = "AUXICOL JET", cant = "1,4 cc/l", mano = "true")
                )
            ),
            Receta(
                codigo = 17908,
                nombre = "T.P.CO 100% SILICONA",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "ÁCIDO ACÉTICO 80%", cant = "4 cc/l", mano = "false"),
                    Componente(nombre = "TUBINGAL RNJ", cant = "20 cc/l", mano = "false"),
                    Componente(nombre = "AUXICOL JET", cant = "2,8 cc/l", mano = "true"),
                    Componente(nombre = "UREA 46%", cant = "15 g/l", mano = "true")
                )
            ),
            Receta(
                codigo = 27815,
                nombre = "LAVADO TINTURA B1",
                maquina = "BRUGMAN 1",
                componentes = listOf(
                    Componente(nombre = "ADRNET SER", cant = "50 cc/l", mano = "false"),
                    Componente(nombre = "TANACID UNA", cant = "6 cc/l", mano = "false")
                )
            ),
            Receta(
                codigo = 27997,
                nombre = "RAME IMPRE.RES ROYOTEC X2+FRD",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "ÁCIDO ACÉTICO 80%", cant = "0,2 cc/l", mano = "false"),
                    Componente(nombre = "AUXICOL JET", cant = "1 cc/l", mano = "true"),
                    Componente(nombre = "AUXICOVER NI 78", cant = "40 cc/l", mano = "false"),
                    Componente(nombre = "APPRETAN N 92100 LIQ.", cant = "25 cc/l", mano = "false"),
                    Componente(nombre = "ALBAFIX FRD", cant = "20 cc/l", mano = "false"),
                )
            ),
            Receta(
                codigo = 28021,
                nombre = "TOB ALGODON 50%",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "ÁCIDO ACÉTICO 80%", cant = "3 cc/l", mano = "false"),
                    Componente(nombre = "TUBINGAL RNJ", cant = "9 cc/l", mano = "false"),
                    Componente(nombre = "AUXICOL JET", cant = "0,35 cc/l", mano = "true")
                )
            ),
            Receta(
                codigo = 28096,
                nombre = "T.P.SILICONA/FRD/UREA",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "ÁCIDO ACÉTICO 80%", cant = "3 cc/l", mano = "false"),
                    Componente(nombre = "TUBINGAL HWS", cant = "50 cc/l", mano = "false"),
                    Componente(nombre = "AUXICOL JET", cant = "0,5 cc/l", mano = "true"),
                    Componente(nombre = "ALBAFIX FRD", cant = "30 cc/l", mano = "false"),
                    Componente(nombre = "UREA 46%", cant = "15 g/l", mano = "true"),
                )
            ),
            Receta(
                codigo = 28100,
                nombre = "ÍNDIGO LAVADO -60%",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "ÁCIDO ACÉTICO 80%", cant = "4 cc/l", mano = "false"),
                    Componente(nombre = "TUBINGAL RNJ", cant = "8 cc/l", mano = "false"),
                    Componente(nombre = "AUXICOL JET", cant = "0,6 cc/l", mano = "true")
                )
            ),
            Receta(
                codigo = 31011,
                nombre = "TRANSMUTACIÓN HUMANA",
                maquina = "OSTHOFF",
                componentes = listOf(
                    Componente(nombre = "AGUA", cant = "35 cc/l", mano = "false"),
                    Componente(nombre = "CARBONO", cant = "20 g/l", mano = "false"),
                    Componente(nombre = "AMONÍACO", cant = "4 cc/l", mano = "false"),
                    Componente(nombre = "CAL VIVA", cant = "1,5 g/l", mano = "false"),
                    Componente(nombre = "FÓSFORO", cant = "0,8 g/l", mano = "true"),
                    Componente(nombre = "SAL", cant = "250 g/l", mano = "true"),
                    Componente(nombre = "SALITRE", cant = "100 g/l", mano = "true"),
                    Componente(nombre = "AZUFRE", cant = "80 g/l", mano = "true")
                )
            ),
            Receta(
                codigo = 3700,
                nombre = "FLUIDO DESPETRIFICADOR",
                maquina = "BRUGMAN",
                componentes = listOf(
                    Componente(nombre = "ÁCIDO NÍTRICO", cant = "30 cc/l", mano = "false"),
                    Componente(nombre = "ETANOL DESTILADO", cant = "70 cc/l", mano = "true"),
                    Componente(nombre = "EXTRACTO DE UVA", cant = "2 cc/l", mano = "true")
                )
            ),
            Receta(
                codigo = 2015,
                nombre = "SOLUCIÓN LCL (EVA-01)",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "LCL OXIGENADO", cant = "80 cc/l", mano = "false"),
                    Componente(nombre = "PIGMENTO ÁMBAR", cant = "15 cc/l", mano = "false"),
                    Componente(nombre = "ESTABILIZADOR SINCR.", cant = "0,4 g/l", mano = "true")
                )
            ),
            Receta(
                codigo = 2402,
                nombre = "IMPREGNACIÓN GLICINIA",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "EXTRACTO DE GLICINIA", cant = "45 cc/l", mano = "true"),
                    Componente(nombre = "TINTE VIOLETA", cant = "12 cc/l", mano = "false"),
                    Componente(nombre = "FIJADOR NICHIRIN", cant = "2,5 g/l", mano = "true")
                )
            ),
            Receta(
                codigo = 845,
                nombre = "SUERO FLUIDO ESPINAL",
                maquina = "OSTHOFF",
                componentes = listOf(
                    Componente(nombre = "FLUIDO ESPINAL", cant = "15 cc/l", mano = "true"),
                    Componente(nombre = "SUERO BASE", cant = "60 cc/l", mano = "false"),
                    Componente(nombre = "CATALIZADOR VAPOR", cant = "3 g/l", mano = "true")
                )
            ),
            Receta(
                codigo = 2077,
                nombre = "BAÑO CRIOGÉNICO NETRUNNER",
                maquina = "SANFOR",
                componentes = listOf(
                    Componente(nombre = "GEL REFRIGERANTE", cant = "90 cc/l", mano = "false"),
                    Componente(nombre = "SOLUCIÓN SALINA", cant = "35 cc/l", mano = "false"),
                    Componente(nombre = "HIELO SINTÉTICO", cant = "150 g/l", mano = "true"),
                    Componente(nombre = "NEUROESTABILIZADOR", cant = "1,2 cc/l", mano = "true")
                )
            )
        )
    )

    val listaRecetas: StateFlow<List<Receta>> = _listaRecetas.asStateFlow()

    private val _recetasFavoritas = MutableStateFlow<List<Receta>>(emptyList())
    val recetasFavoritas: StateFlow<List<Receta>> = _recetasFavoritas.asStateFlow()

    fun alternarFavorito(receta: Receta) {
        val yaEsFavorita = _recetasFavoritas.value.any { it.codigo == receta.codigo }
        _recetasFavoritas.value = if (yaEsFavorita) {
            _recetasFavoritas.value.filter { it.codigo != receta.codigo }
        } else {
            _recetasFavoritas.value + receta
        }
    }

    private val _historial = MutableStateFlow<List<RegistroHistorial>>(emptyList())
    val historial: StateFlow<List<RegistroHistorial>> = _historial.asStateFlow()

    fun registrarAjuste(recetaOrigen: Receta, recetaDestino: Receta) {
        val siguienteCodigo = (_historial.value.maxOfOrNull { it.codigoAjuste } ?: 0) + 1
        val fechaActual = SimpleDateFormat("dd/MM/yyyy - hh:mm a", Locale.JAPAN).format(Date())

        val nuevoRegistro = RegistroHistorial(
            codigoAjuste = siguienteCodigo,
            recetaOrigen = recetaOrigen.nombre,
            recetaDestino = recetaDestino.nombre,
            maquina = recetaDestino.maquina,
            fecha = fechaActual
        )

        _historial.value = listOf(nuevoRegistro) + _historial.value
    }

    fun CreateReceta (nuevaReceta: Receta){
        _listaRecetas.value += nuevaReceta
    }

    fun ReadReceta (codigo: Int): Receta?{
        return _listaRecetas.value.find { it.codigo == codigo }
    }

    fun UpdateReceta(codigoOriginal: Int, recetaActualizada: Receta) {
        _listaRecetas.value = _listaRecetas.value.map {
            if (it.codigo == codigoOriginal) recetaActualizada else it
        }
        _recetasFavoritas.value = _recetasFavoritas.value.map {
            if (it.codigo == codigoOriginal) recetaActualizada else it
        }
    }

    fun DeleteReceta(codigo: Int){
        _listaRecetas.value = _listaRecetas.value.filter { it.codigo != codigo }
        _recetasFavoritas.value = _recetasFavoritas.value.filter { it.codigo != codigo }
    }
}