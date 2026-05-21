package br.ulbra.passoscontador;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txt1, txt2, txt3;

    ImageView imgpaso;

    EditText edt1;

    RadioButton rb1, rb2, rb3;

    CheckBox cb1, cb2;

    Button btncalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // TXTs
        txt1 = findViewById(R.id.txt1);
        txt2 = findViewById(R.id.txt2);
        txt3 = findViewById(R.id.txt3);

        // IMGs
        imgpaso = findViewById(R.id.imgpaso);

        // EDITTEXTs
        edt1 = findViewById(R.id.edt1);

        // RADIOBUTTONS
        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);

        // CHECKBOXs
        cb1 = findViewById(R.id.cb1);
        cb2 = findViewById(R.id.cb2);

        // BOTÕES
        btncalcular = findViewById(R.id.btncalcular);

        // CHECKBOXES

        cb1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (cb1.isChecked()) {

                    cb2.setChecked(false);

                }

            }
        });

        cb2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (cb2.isChecked()) {

                    cb1.setChecked(false);

                }

            }
        });

        // BUTTON CALCULAR

        btncalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



                if (edt1.getText().toString().isEmpty()) {

                    txt3.setText("Digite a quantidade de passos!");

                    return;
                }



                if (!rb1.isChecked() &&
                        !rb2.isChecked() &&
                        !rb3.isChecked()) {

                    txt3.setText("Selecione o tamanho do passo!");

                    return;
                }

                int passos = Integer.parseInt(edt1.getText().toString());

                double tamanhoPasso = 0;



                if (rb1.isChecked()) {

                    tamanhoPasso = 0.5;

                }



                if (rb2.isChecked()) {

                    tamanhoPasso = 0.7;

                }



                if (rb3.isChecked()) {

                    tamanhoPasso = 1.0;

                }

                // CÁLCULO

                double distancia = passos * tamanhoPasso;



                if (cb1.isChecked()) {

                    distancia = distancia * 1.10;

                }

                // RESULTADO

                txt3.setText(
                        "Passos dados: " + passos +
                                "\n\nDistância percorrida: " +
                                String.format("%.2f", distancia) +
                                " metros"
                );

            }
        });

    }
}