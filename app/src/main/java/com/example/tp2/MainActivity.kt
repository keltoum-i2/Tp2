package com.example.tp2

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    var editNom: EditText? = null
    var editPass: EditText? = null
    var editEmail: EditText? = null
    var btnEnvoyer: Button? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        editNom = findViewById(R.id.edittext_nom);
        editPass = findViewById(R.id.editext_pass);
        editEmail = findViewById(R.id.editext_email);
        btnEnvoyer = findViewById(R.id.btn_envoyer);

        btnEnvoyer!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                // Récupération des valeurs saisies

                val nom = editNom!!.getText().toString()
                val pass = editPass!!.getText().toString()
                val email = editEmail!!.getText().toString()
                val message = "Nom : " + nom + "\nMot de passe : " + pass + "\nEmail : " + email
                Toast.makeText(this@MainActivity, message, Toast.LENGTH_LONG).show()
            }
        })
    }
}