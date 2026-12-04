package com.example.kostki;
 
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;
 
import androidx.appcompat.app.AppCompatActivity;
 
import java.util.ArrayList;
import java.util.Random;
 
public class MainActivity extends AppCompatActivity {
 
    private static final int MIN_KOSTEK = 1;
    private static final int MAX_KOSTEK = 100;
    private static final int KOSTEK_W_WIERSZU = 5;
 
    private EditText editTextLiczbaKostek;
    private GridLayout gridKostki;
    private TextView textViewWyniki;
 
    private final ArrayList<Integer> wyniki = new ArrayList<>();
    private final Random random = new Random();
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
 
        editTextLiczbaKostek = findViewById(R.id.editTextLiczbaKostek);
        gridKostki = findViewById(R.id.gridKostki);
        textViewWyniki = findViewById(R.id.textViewWyniki);
 
        Button buttonLosuj = findViewById(R.id.buttonLosuj);
        Button buttonRosnaco = findViewById(R.id.buttonRosnaco);
        Button buttonMalejaco = findViewById(R.id.buttonMalejaco);
 
        buttonLosuj.setOnClickListener(v -> losujKostki());
        buttonRosnaco.setOnClickListener(v -> {
            if (!sprawdzCzyWylosowano()) return;
            sortujRosnaco(wyniki);
            odswiezWidok();
        });
        buttonMalejaco.setOnClickListener(v -> {
            if (!sprawdzCzyWylosowano()) return;
            sortujMalejaco(wyniki);
            odswiezWidok();
        });
    }
 

 
    private void losujKostki() {
        String tekst = editTextLiczbaKostek.getText().toString().trim();
        int liczba;
 
        try {
            liczba = Integer.parseInt(tekst);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Wpisz poprawną liczbę całkowitą", Toast.LENGTH_SHORT).show();
            return;
        }
 
        if (liczba < MIN_KOSTEK || liczba > MAX_KOSTEK) {
            Toast.makeText(this,
                    "Liczba kostek musi być z zakresu od " + MIN_KOSTEK + " do " + MAX_KOSTEK,
                    Toast.LENGTH_SHORT).show();
            return;
        }
 

        wyniki.clear();
        for (int i = 0; i < liczba; i++) {
            wyniki.add(random.nextInt(6) + 1); // 1..6
        }
        odswiezWidok();
    }
 
    private boolean sprawdzCzyWylosowano() {
        if (wyniki.isEmpty()) {
            Toast.makeText(this, "Najpierw należy wylosować kostki", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
 

 

    private void sortujRosnaco(ArrayList<Integer> lista) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            boolean zamieniono = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (lista.get(j) > lista.get(j + 1)) {
                    int temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                    zamieniono = true;
                }
            }
            if (!zamieniono) break;
        }
    }
 

    private void sortujMalejaco(ArrayList<Integer> lista) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            int indeksMax = i;
            for (int j = i + 1; j < n; j++) {
                if (lista.get(j) > lista.get(indeksMax)) {
                    indeksMax = j;
                }
            }
            if (indeksMax != i) {
                int temp = lista.get(i);
                lista.set(i, lista.get(indeksMax));
                lista.set(indeksMax, temp);
            }
        }
    }
 

 
    private void odswiezWidok() {

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < wyniki.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(wyniki.get(i));
        }
        textViewWyniki.setText(sb.toString());
 

        gridKostki.removeAllViews();
        gridKostki.setColumnCount(KOSTEK_W_WIERSZU);
 
        int rozmiar = dpNaPx(48);
        int margines = dpNaPx(3);
 
        for (int wartosc : wyniki) {
            TextView kostka = new TextView(this);
            kostka.setText(String.valueOf(wartosc));
            kostka.setTextSize(22);
            kostka.setTextColor(Color.BLACK);
            kostka.setGravity(Gravity.CENTER);
            kostka.setTypeface(null, android.graphics.Typeface.BOLD);
 
            GradientDrawable tlo = new GradientDrawable();
            tlo.setColor(Color.WHITE);
            tlo.setCornerRadius(dpNaPx(8));
            tlo.setStroke(dpNaPx(2), Color.DKGRAY);
            kostka.setBackground(tlo);
 
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = rozmiar;
            params.height = rozmiar;
            params.setMargins(margines, margines, margines, margines);
            kostka.setLayoutParams(params);
 
            gridKostki.addView(kostka);
        }
    }
 
    private int dpNaPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}