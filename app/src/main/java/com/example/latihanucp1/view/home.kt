package com.example.latihanucp1.view


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.latihanucp1.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun home(
    modifier: Modifier = Modifier,
    OnToFormBtnClick: () -> Unit,
    OnToFotoBtnClick: () -> Unit,
    OnTotampilBtnClick: () -> Unit,
    OnToAboutBtnClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF8FABD4))
            .padding(top = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .background(Color(0xFFB56BFF))
                .padding(vertical = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(text = stringResource(R.string.welcome))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ====== BARIS 1 ======
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Card(
                modifier = Modifier
                    .size(width = 150.dp, height = 150.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painter = painterResource(R.drawable.gajah1),
                        contentDescription = null,
                        modifier = Modifier
                            .size(80.dp)
                            .padding(top = 16.dp)
                    )
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp),
                        onClick = OnToFotoBtnClick,
                    ) {
                        Text(stringResource(id = R.string.kefoto))
                    }
                }
            }

            Card(
                modifier = Modifier
                    .size(width = 150.dp, height = 150.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painter = painterResource(R.drawable.gajah1),
                        contentDescription = null,
                        modifier = Modifier
                            .size(80.dp)
                            .padding(top = 16.dp)
                    )
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp),
                        onClick = OnToAboutBtnClick,
                    ) {
                        Text(stringResource(id = R.string.keabout))
                    }
                }
            }
        }

        // ====== BARIS 2 ======
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Card(
                modifier = Modifier
                    .size(width = 150.dp, height = 150.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painter = painterResource(R.drawable.gajah1),
                        contentDescription = null,
                        modifier = Modifier
                            .size(80.dp)
                            .padding(top = 16.dp)
                    )
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp),
                        onClick = OnToFormBtnClick,
                    ) {
                        Text(stringResource(id = R.string.keForm))
                    }
                }
            }

            Card(
                modifier = Modifier
                    .size(width = 150.dp, height = 150.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painter = painterResource(R.drawable.gajah1),
                        contentDescription = null,
                        modifier = Modifier
                            .size(80.dp)
                            .padding(top = 16.dp)
                    )
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp),
                        onClick = OnTotampilBtnClick,
                    ) {
                        Text(stringResource(id = R.string.ketampil))
                    }
                }
            }
        }
    }
}