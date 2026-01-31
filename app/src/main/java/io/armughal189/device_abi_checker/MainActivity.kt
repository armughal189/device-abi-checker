package io.armughal189.device_abi_checker

import android.content.ClipData
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      App()
    }
  }

  @OptIn(ExperimentalMaterial3Api::class)
  @Composable
  fun App() {
    val scope = rememberCoroutineScope()
    val final = stringResource(R.string.abi, Build.SUPPORTED_ABIS.first())
    val clipboardManager = LocalClipboard.current

    Scaffold(
      modifier = Modifier.fillMaxSize(),
      topBar = {
        TopAppBar(title = {
          Icon(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = stringResource(R.string.app_name),
            modifier = Modifier
              .fillMaxWidth()
              .size(24.dp)
              .semantics {
                heading()
            })
        })
      }) { innerPadding ->
      Column(
        modifier = Modifier.padding(innerPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
      ) {
        Icon(
          imageVector = Icons.Filled.Memory,
          contentDescription = final,
          modifier = Modifier.fillMaxWidth(),
        )
        IconButton(
          onClick = {
            val entry = ClipEntry(ClipData.newPlainText("ABIInfo", final))
            scope.launch {
              clipboardManager.setClipEntry(entry)
            }
          },
          modifier = Modifier.fillMaxWidth()
        ) {
          Icon(
            imageVector = Icons.Filled.ContentCopy,
            contentDescription = stringResource(R.string.copy)
          )
        }
        IconButton(
          onClick = {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
              type = "text/plain"
              putExtra(Intent.EXTRA_TEXT, final)
            }

            this@MainActivity.startActivity(Intent.createChooser(shareIntent, "Share via"))
          },
          modifier = Modifier.fillMaxWidth()
        ) {
          Icon(
            imageVector = Icons.Filled.Share,
            contentDescription = stringResource(R.string.share)
          )
        }
      }
    }
  }
}
