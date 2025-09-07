package cl.ipvg.notasinformacion;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast; // Para mostrar mensajes rápidos al usuario

public class MainActivity extends AppCompatActivity {

    // 1. Declarar las variables para los elementos de la UI
    private EditText etNombre, etCarrera, etNota1, etNota2, etNota3;
    private Button btnCalcular;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Conecta este Activity con su diseño XML

        // 2. Inicializar las variables conectándolas con sus IDs del XML
        etNombre = findViewById(R.id.etNombre);
        etCarrera = findViewById(R.id.etCarrera);
        etNota1 = findViewById(R.id.etNota1);
        etNota2 = findViewById(R.id.etNota2);
        etNota3 = findViewById(R.id.etNota3);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        // 3. Establecer un "OnClickListener" para el botón
        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularNotasYMostrarInformacion();
            }
        });
    }

    // Método que contiene la lógica para calcular y mostrar la información
    private void calcularNotasYMostrarInformacion() {
        // Obtener los textos de los EditText
        String nombre = etNombre.getText().toString().trim(); // .trim() para quitar espacios al inicio/final
        String carrera = etCarrera.getText().toString().trim();
        String sNota1 = etNota1.getText().toString().trim();
        String sNota2 = etNota2.getText().toString().trim();
        String sNota3 = etNota3.getText().toString().trim();

        // Validar que los campos de nombre y carrera no estén vacíos
        if (nombre.isEmpty()) {
            etNombre.setError("El nombre es requerido");
            return; // Detiene la ejecución si hay error
        }
        if (carrera.isEmpty()) {
            etCarrera.setError("La carrera es requerida");
            return;
        }

        // Validar que las notas no estén vacías y sean números
        if (sNota1.isEmpty() || sNota2.isEmpty() || sNota3.isEmpty()) {
            Toast.makeText(this, "Por favor, ingresa las 3 notas.", Toast.LENGTH_SHORT).show();
            return;
        }

        double nota1, nota2, nota3;
        try {
            nota1 = Double.parseDouble(sNota1);
            nota2 = Double.parseDouble(sNota2);
            nota3 = Double.parseDouble(sNota3);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Por favor, ingresa solo números válidos para las notas.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validar que las notas estén en un rango razonable (ej. 0 a 10)
        if (nota1 < 0 || nota1 > 10 || nota2 < 0 || nota2 > 10 || nota3 < 0 || nota3 > 10) {
            Toast.makeText(this, "Las notas deben estar entre 0 y 10.", Toast.LENGTH_SHORT).show();
            return;
        }


        // Calcular el promedio
        double promedio = (nota1 + nota2 + nota3) / 3.0;

        // Construir el mensaje de resultado
        String mensajeResultado = "Nombre: " + nombre + "\n" +
                "Carrera: " + carrera + "\n" +
                "Notas: " + sNota1 + ", " + sNota2 + ", " + sNota3 + "\n" +
                String.format("Promedio: %.2f", promedio); // Formatea el promedio a 2 decimales

        // Mostrar el resultado en el TextView
        tvResultado.setText(mensajeResultado);
    }
}