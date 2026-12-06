package com.example.gestorbaos.ui.theme.navegacion

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.gestorbaos.ui.theme.screen.AjusteScreen
import com.example.gestorbaos.ui.theme.screen.DetalleScreen
import com.example.gestorbaos.ui.theme.screen.FormularioScreen
import com.example.gestorbaos.ui.theme.screen.HistorialScreen
import com.example.gestorbaos.ui.theme.screen.HomeScreen
import com.example.gestorbaos.ui.theme.screen.PerfilScreen
import com.example.gestorbaos.ui.theme.screen.RecetasScreen
import com.example.gestorbaos.ui.theme.screen.RegistroHistorial
import com.example.gestorbaos.viewmodel.RecetasViewModel

object Rutas {
    const val HOME = "home"
    const val RECETAS = "recetas"
    const val HISTORIAL = "historial"
    const val PERFIL = "perfil"
    const val DETALLE = "detalle/{codigo}"
    const val NUEVA_RECETA = "nueva_receta"
    const val EDITAR_RECETA = "editar_receta/{codigo}"
    const val AJUSTE = "ajuste?recetaId={recetaId}"

    fun editarRecetaConId(codigo: Int) = "editar_receta/$codigo"
    fun detalleConId(codigo: Int) = "detalle/$codigo"
    fun ajusteConId(codigo: Int? = null) = if (codigo != null) "ajuste?recetaId=$codigo" else "ajuste"
}

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier,
    viewModel: RecetasViewModel = viewModel()
) {
    val listaRecetas by viewModel.listaRecetas.collectAsStateWithLifecycle()
    val recetasFavoritas by viewModel.recetasFavoritas.collectAsStateWithLifecycle()
    val listaHistorial by viewModel.historial.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Rutas.HOME,
        modifier = modifier
    ) {

        composable(Rutas.HOME) {
            HomeScreen(
                recetasFavoritas = recetasFavoritas,
                onRecetaClick = { id -> navController.navigate(Rutas.detalleConId(id)) },
                onNuevaRecetaClick = { navController.navigate(Rutas.NUEVA_RECETA) },
                onAjusteClick = { navController.navigate(Rutas.ajusteConId()) }
            )
        }

        composable(Rutas.RECETAS) {
            RecetasScreen(
                recetas = listaRecetas,
                onRecetaClick = { navController.navigate(Rutas.detalleConId(it)) }
            )
        }

        composable(Rutas.HISTORIAL) {
            HistorialScreen(historial = listaHistorial)
        }

        composable(Rutas.PERFIL) {
            PerfilScreen()
        }

        composable(
            route = Rutas.DETALLE,
            arguments = listOf(navArgument("codigo") { type = NavType.IntType })
        ) { backStackEntry ->
            val codigo = backStackEntry.arguments?.getInt("codigo") ?: 0
            val recetaSeleccionada = listaRecetas.find { it.codigo == codigo }

            recetaSeleccionada?.let { receta ->
                DetalleScreen(
                    receta = receta,
                    esFavorita = recetasFavoritas.any { it.codigo == codigo },
                    onAlternarFavorito = { viewModel.alternarFavorito(receta) },
                    onEditClick = { navController.navigate(Rutas.editarRecetaConId(codigo)) },
                    onDeleteClick = {
                        viewModel.DeleteReceta(codigo)
                        navController.popBackStack()
                    },
                    onIniciarAjusteClick = { id -> navController.navigate(Rutas.ajusteConId(id)) }
                )
            }
        }

        composable(Rutas.NUEVA_RECETA) {
            FormularioScreen(
                recetasExistentes = listaRecetas,
                onSaveClick = { nuevaReceta ->
                    viewModel.CreateReceta(nuevaReceta)
                    navController.popBackStack()
                },
                onCancelarClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Rutas.EDITAR_RECETA,
            arguments = listOf(navArgument("codigo") { type = NavType.IntType })
        ) { backStackEntry ->
            val codigoOriginal = backStackEntry.arguments?.getInt("codigo") ?: 0

            FormularioScreen(
                modifier = Modifier,
                recetaInicial = viewModel.ReadReceta(codigoOriginal),
                recetasExistentes = listaRecetas,
                onSaveClick = { recetaActualizada ->
                    viewModel.UpdateReceta(codigoOriginal, recetaActualizada)
                    if (recetaActualizada.codigo != codigoOriginal) {
                        navController.navigate(Rutas.detalleConId(recetaActualizada.codigo)) {
                            popUpTo(Rutas.DETALLE) { inclusive = true }
                        }
                    } else {
                        navController.popBackStack()
                    }
                },
                onCancelarClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Rutas.AJUSTE,
            arguments = listOf(
                navArgument("recetaId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val recetaId = backStackEntry.arguments?.getInt("recetaId").takeIf { it != -1 }

            AjusteScreen(
                recetas = listaRecetas,
                recetaInicialId = recetaId,
                onAjusteCalculado = { origen, destino ->
                    viewModel.registrarAjuste(origen, destino)
                }
            )
        }
    }
}