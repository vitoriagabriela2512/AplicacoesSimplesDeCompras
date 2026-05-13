package br.ulbra.aplicaoessimplesdecompras;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    CheckBox chkarroz, chkleite, chkcarne, chkfeijao, chkrefrigerante;
    Button bttotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        chkarroz = findViewById(R.id.chkArroz);
        chkcarne = findViewById(R.id.chkCarne);
        chkfeijao = findViewById(R.id.chkFeijao);
        chkleite = findViewById(R.id.chkLeite);
        chkrefrigerante = findViewById(R.id.chkCoca);

        bttotal = findViewById(R.id.btnTotal);

        bttotal.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                double total = 0;

                if (chkarroz.isChecked()) {
                    total += 2.69;
                }

                if (chkleite.isChecked()) {
                    total += 5.00;
                }

                if (chkcarne.isChecked()) {
                    total += 10.00;
                }

                if (chkfeijao.isChecked()) {
                    total += 2.30;
                }

                if (chkrefrigerante.isChecked()) {
                    total += 2.00;
                }

                AlertDialog.Builder dialogo =
                        new AlertDialog.Builder(MainActivity.this);

                dialogo.setTitle("Sistema de Compras");

                dialogo.setMessage(
                        "Valor total da compra: R$ "
                                + String.format("%.2f", total)
                );

                dialogo.setNeutralButton("OK", null);

                dialogo.show();
            }
        });
    }
}