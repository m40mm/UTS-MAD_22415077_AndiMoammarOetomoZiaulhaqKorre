package com.example.andimoammar_tugasuts;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity untuk aplikasi MrPotato.
 * Mengelola interaksi pengguna terhadap bagian tubuh dan aksesoris karakter MrPotato,
 * serta menampilkan identitas pengembang (Andi Moammar Oetomo Ziaulhaq Korre - 22415077).
 */
public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    // Deklarasi View untuk bagian tubuh dan aksesoris MrPotato
    private ImageView imgBody, imgEars, imgArms, imgShoes, imgEyes, imgMouth;
    private ImageView imgEyebrows, imgMustache, imgNose, imgGlasses, imgHat;

    // Deklarasi CheckBox untuk kontrol bagian tubuh dan aksesoris
    private CheckBox cbHat, cbEyebrows, cbNose, cbEars, cbArms;
    private CheckBox cbMouth, cbEyes, cbMustache, cbGlasses, cbShoes;

    // Deklarasi Tombol Aksi Massal
    private Button btnShowAll, btnHideAll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Activity dibuat");
        setContentView(R.layout.activity_main);

        // Inisialisasi seluruh komponen View dari layout XML
        initViews();

        // Mengatur listener untuk setiap CheckBox menggunakan method bantuan (helper)
        setupCheckboxes();

        // Mengatur aksi untuk tombol Tampilkan Semua dan Sembunyikan Semua
        setupBulkActionButtons();
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: Activity dimulai");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: Activity dilanjutkan (visible)");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: Activity dijeda");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: Activity dihentikan");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Activity dihancurkan");
    }

    /**
     * Method bantuan untuk menginisialisasi seluruh komponen View dari layout XML.
     */
    private void initViews() {
        // Inisialisasi ImageView aksesoris dan bagian tubuh
        imgBody = findViewById(R.id.imgBody);
        imgBody.setVisibility(View.VISIBLE); // Badan tampil permanen

        imgEars = findViewById(R.id.imgEars);
        imgArms = findViewById(R.id.imgArms);
        imgShoes = findViewById(R.id.imgShoes);
        imgEyes = findViewById(R.id.imgEyes);
        imgMouth = findViewById(R.id.imgMouth);
        imgEyebrows = findViewById(R.id.imgEyebrows);
        imgMustache = findViewById(R.id.imgMustache);
        imgNose = findViewById(R.id.imgNose);
        imgGlasses = findViewById(R.id.imgGlasses);
        imgHat = findViewById(R.id.imgHat);

        // Inisialisasi CheckBox kontrol
        cbHat = findViewById(R.id.cbHat);
        cbEyebrows = findViewById(R.id.cbEyebrows);
        cbNose = findViewById(R.id.cbNose);
        cbEars = findViewById(R.id.cbEars);
        cbArms = findViewById(R.id.cbArms);
        cbMouth = findViewById(R.id.cbMouth);
        cbEyes = findViewById(R.id.cbEyes);
        cbMustache = findViewById(R.id.cbMustache);
        cbGlasses = findViewById(R.id.cbGlasses);
        cbShoes = findViewById(R.id.cbShoes);

        // Inisialisasi Tombol Aksi Massal
        btnShowAll = findViewById(R.id.btnShowAll);
        btnHideAll = findViewById(R.id.btnHideAll);
    }

    /**
     * Mendaftarkan listener perubahan status pada setiap CheckBox tanpa duplikasi kode.
     */
    private void setupCheckboxes() {
        registerCheckboxListener(cbHat, imgHat, getString(R.string.cb_hat));
        registerCheckboxListener(cbEyebrows, imgEyebrows, getString(R.string.cb_eyebrows));
        registerCheckboxListener(cbNose, imgNose, getString(R.string.cb_nose));
        registerCheckboxListener(cbEars, imgEars, getString(R.string.cb_ears));
        registerCheckboxListener(cbArms, imgArms, getString(R.string.cb_arms));
        registerCheckboxListener(cbMouth, imgMouth, getString(R.string.cb_mouth));
        registerCheckboxListener(cbEyes, imgEyes, getString(R.string.cb_eyes));
        registerCheckboxListener(cbMustache, imgMustache, getString(R.string.cb_mustache));
        registerCheckboxListener(cbGlasses, imgGlasses, getString(R.string.cb_glasses));
        registerCheckboxListener(cbShoes, imgShoes, getString(R.string.cb_shoes));
    }

    /**
     * Method helper untuk menghubungkan CheckBox dengan ImageView pasangannya.
     *
     * @param checkBox  Elemen CheckBox pengendali
     * @param imageView Elemen ImageView bagian tubuh/aksesoris
     * @param labelName Nama komponen untuk pesan Toast dan Log
     */
    private void registerCheckboxListener(CheckBox checkBox, ImageView imageView, String labelName) {
        if (checkBox != null && imageView != null) {
            checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                imageView.setVisibility(isChecked ? View.VISIBLE : View.INVISIBLE);

                String statusText = isChecked ?
                        getString(R.string.toast_shown, labelName) :
                        getString(R.string.toast_hidden, labelName);

                Toast.makeText(MainActivity.this, statusText, Toast.LENGTH_SHORT).show();
                Log.d(TAG, "Checkbox " + labelName + " diubah menjadi: " + (isChecked ? "VISIBLE" : "INVISIBLE"));
            });
        }
    }

    /**
     * Mengatur aksi untuk tombol Tampilkan Semua dan Sembunyikan Semua.
     */
    private void setupBulkActionButtons() {
        btnShowAll.setOnClickListener(v -> {
            setAllComponentsState(true);
            Toast.makeText(MainActivity.this, R.string.toast_all_shown, Toast.LENGTH_SHORT).show();
            Log.d(TAG, "Tombol Tampilkan Semua diklik");
        });

        btnHideAll.setOnClickListener(v -> {
            setAllComponentsState(false);
            Toast.makeText(MainActivity.this, R.string.toast_all_hidden, Toast.LENGTH_SHORT).show();
            Log.d(TAG, "Tombol Sembunyikan Semua diklik");
        });
    }

    /**
     * Mengatur status centang seluruh CheckBox secara massal.
     * Perubahan pada CheckBox akan secara otomatis memicu listener dan memperbarui visibilitas ImageView.
     *
     * @param show true untuk mencentang semua, false untuk menghilangkan centang semua
     */
    private void setAllComponentsState(boolean show) {
        cbHat.setChecked(show);
        cbEyebrows.setChecked(show);
        cbNose.setChecked(show);
        cbEars.setChecked(show);
        cbArms.setChecked(show);
        cbMouth.setChecked(show);
        cbEyes.setChecked(show);
        cbMustache.setChecked(show);
        cbGlasses.setChecked(show);
        cbShoes.setChecked(show);
    }
}
