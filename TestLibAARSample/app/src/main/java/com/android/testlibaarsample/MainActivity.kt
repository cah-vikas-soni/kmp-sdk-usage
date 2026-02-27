package com.android.testlibaarsample

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.android.testlibaarsample.ui.theme.TestLibAARSampleTheme
import com.cardinalhealth.vantus.shared.ApiRequestBuilder
import com.cardinalhealth.vantus.shared.config.Endpoints
import com.cardinalhealth.vantus.shared.domain.ApiResponse
import com.cardinalhealth.vantus.shared.domain.User
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestLibAARSampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }

                LaunchedEffect(Unit) {
                    lifecycleScope.launch {
                        val response = ApiRequestBuilder()
                            .endpoint(Endpoints.GET_USERS)
                            .execute()

                        when (response) {
                            is ApiResponse.Success -> {
                                val users = response.data as List<User>
                                Log.d("SDKDemo", "Fetched ${users.size} users")
                            }
                            is ApiResponse.Error -> {
                                Log.e("SDKDemo", "Error ${response.code}: ${response.message}")
                            }
                            is ApiResponse.Partial -> {
                                Log.w("SDKDemo", "Partial data: ${response.warnings}")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TestLibAARSampleTheme {
        Greeting("Android")
    }
}