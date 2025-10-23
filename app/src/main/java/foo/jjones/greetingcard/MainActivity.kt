package foo.jjones.greetingcard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import foo.jjones.greetingcard.ui.theme.GreetingCardTheme

//class MainActivity : ComponentActivity() {
//	override fun onCreate(savedInstanceState: Bundle?) {
//		super.onCreate(savedInstanceState)
//		enableEdgeToEdge()
//		setContent {
//			GreetingCardTheme {
//				Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//					Greeting(
//						name = "Android",
//						modifier = Modifier.padding(innerPadding)
//					)
//				}
//			}
//		}
//	}
//}
//

// The onCreate() function is the entry point to this Android app and calls other functions to build the user interface.
// In Kotlin programs, the main() function is the entry point/starting point of execution.
// In Android apps, the onCreate() function fills that role.
//
//The setContent() function within the onCreate() function is used to define your layout through composable functions.
// All functions marked with the @Composable annotation can be called from the setContent() function or from other Composable functions.
// The annotation tells the Kotlin compiler that this function is used by Jetpack Compose to generate the UI.
class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContent {
			GreetingCardTheme {
				// A surface container using the 'background' color from the theme
				Surface(
					modifier = Modifier.fillMaxSize(),
					color = MaterialTheme.colorScheme.background
				) {
					Greeting("Android")
				}
			}
		}
	}
}

// To set a different background color for your introduction,
//   you'll need to surround your text with a Surface.
//   A Surface is a container that represents a section of UI where you can alter the appearance,
//   such as the background color or border.

// A Modifier is used to augment or decorate a composable. 
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
	Surface(color = Color.Blue) {
		Text(
			text = "Hi, my name is $name!",
			modifier = modifier
		)
	}
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//	Text(
//		text = "Hello $name!",
//		modifier = modifier
//	)
//}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
	GreetingCardTheme {
		Greeting("Android")
	}
}

