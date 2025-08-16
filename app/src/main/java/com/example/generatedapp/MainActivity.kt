package com.example.generatedapp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.generatedapp.ui.theme.GeneratedAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GeneratedAppTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    ```kotlin
@Composable
fun KidCalculatorUI(viewModel: KidCalculatorViewModel = viewModel()) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Kid Calculator", style = MaterialTheme.typography.h5)
        // Display the current calculation
        Text(text = viewModel.currentCalculation, style = MaterialTheme.typography.bodyMedium)

        // Number Pad
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NumberButton("7", viewModel)
            NumberButton("8", viewModel)
            NumberButton("9", viewModel)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NumberButton("4", viewModel)
            NumberButton("5", viewModel)
            NumberButton("6", viewModel)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NumberButton("1", viewModel)
            NumberButton("2", viewModel)
            NumberButton("3", viewModel)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NumberButton("0", viewModel)
            OperationButton("+", viewModel)
            OperationButton("-", viewModel)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OperationButton("*", viewModel)
            OperationButton("/", viewModel)
            EqualsButton("=", viewModel)
        }


        //Result
        Text(text = "Result: ${viewModel.result}", style = MaterialTheme.typography.h6)

    }
}

@Composable
fun NumberButton(number: String, viewModel: KidCalculatorViewModel) {
    Button(onClick = { viewModel.onNumberClick(number) }) {
        Text(number)
    }
}

@Composable
fun OperationButton(operation: String, viewModel: KidCalculatorViewModel) {
    Button(onClick = { viewModel.onOperationClick(operation) }) {
        Text(operation)
    }
}

@Composable
fun EqualsButton(operation: String, viewModel: KidCalculatorViewModel) {
    Button(onClick = { viewModel.onEqualsClick() }) {
        Text(operation)
    }
}

class KidCalculatorViewModel : ViewModel() {
    var currentCalculation by mutableStateOf("")
    var result by mutableStateOf("")

    fun onNumberClick(number: String) {
        currentCalculation += number
    }

    fun onOperationClick(operation: String) {
        currentCalculation += operation
    }

    fun onEqualsClick() {
        try {
            result = evaluateExpression(currentCalculation).toString()
        } catch (e: Exception) {
            result = "Error"
        }
        currentCalculation = ""
    }

    private fun evaluateExpression(expression: String): Double {
        return try {
            expression.toDouble() //Handle simple numbers
        } catch (e: NumberFormatException) {
            //Implement more sophisticated expression evaluation here.  This is a placeholder.
            0.0
        }
    }

}

    KidCalculatorUI()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun KidCalculatorUIPreview() {
    KidCalculatorUI()
}
```
