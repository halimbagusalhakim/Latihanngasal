package com.example.latihanucp1

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.latihanucp1.view.FormulirPendaftaran
import com.example.latihanucp1.view.TampilData
import com.example.latihanucp1.view.about
import com.example.latihanucp1.view.foto
import com.example.latihanucp1.view.home

enum class Navigasi{
    Formulirku,
    Tampil,
    about,
    foto,
    Home
}

@Composable
fun DataApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier
) {
    Scaffold { isiRuang ->
        NavHost(
            navController = navController,
            startDestination = Navigasi.Home.name,
            modifier = Modifier.padding(isiRuang)
        )
        {

            composable(route = Navigasi.Home.name) {
                home(
                    OnToFormBtnClick = {
                        navController.navigate(Navigasi.Formulirku.name)
                    },
                    OnToFotoBtnClick = {
                        navController.navigate(Navigasi.foto.name)
                    },
                    OnTotampilBtnClick = {
                        navController.navigate(Navigasi.Tampil.name)
                    },
                    OnToAboutBtnClick = {
                        navController.navigate(Navigasi.about.name)
                    }
                )
            }
            // 🔹 Halaman Formulir
            composable(route = Navigasi.Formulirku.name) {
                FormulirPendaftaran() // ganti dengan nama Composable halaman form kamu
            }

            // 🔹 Halaman Tampil
            composable(route = Navigasi.Tampil.name) {
                TampilData() // ganti dengan Composable tampilan data
            }

            // 🔹 Halaman Foto
            composable(route = Navigasi.foto.name) {
                foto() // ganti dengan Composable halaman foto kamu
            }

            // 🔹 Halaman About
            composable(route = Navigasi.about.name) {
                about() // ganti dengan Composable halaman about
            }
        }
    }
}
