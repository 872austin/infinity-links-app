package com.infinitylinks.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph
import com.infinitylinks.app.auth.AuthViewModel
import com.infinitylinks.app.navigation.NavGraph
import com.infinitylinks.app.ui.theme.InfinityLinksTheme

class MainActivity<AuthViewModel> : ComponentActivity() {
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InfinityLinksTheme {
                Surface(modifier = Modifier) {
                    NavGraph(
                        authViewModel = authViewModel,
                        navGraphNavigator = TODO()
                    )
                }
            }
        }
    }
}
