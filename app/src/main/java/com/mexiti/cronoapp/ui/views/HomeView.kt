package com.mexiti.cronoapp.ui.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mexiti.cronoapp.R
import com.mexiti.cronoapp.ui.components.FloatButton
import com.mexiti.cronoapp.ui.components.MainTitle
import com.mexiti.cronoapp.viewmodel.DataViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(
    navController: NavController,
    dataVM: DataViewModel
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = stringResource(id = R.string.app_name)) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        floatingActionButton = {
            FloatButton {
                navController.navigate("AddView")
            }
        }
    ) {
        ContentHomeView(
            it = it,
            navController = navController,
            dataVM = dataVM
        )
    }
}

@Composable
fun ContentHomeView(
    it: PaddingValues,
    navController: NavController,
    dataVM: DataViewModel
) {
    val lista by dataVM.cronosList.collectAsState()

    Column(
        modifier = Modifier.padding(it)
    ) {
        LazyColumn {
            items(lista) { item ->
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .clickable {
                            navController.navigate("EditView/${item.id}")
                        }
                ) {
                    Text(text = item.title + " - " + item.crono)

                    Text(
                        text = "Eliminar",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .clickable {
                                dataVM.deleteCrono(item)
                            }
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeViewPreview() {
    // HomeView()
}