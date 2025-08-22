package br.guilherme.cadastrolivros

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.guilherme.cadastrolivros.models.Livro
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtNomeL = findViewById<EditText>(R.id.edt_livro_nome)
        val edtAutorL = findViewById<EditText>(R.id.edt_livro_autor)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastra_livro)
        val fabConsulta = findViewById<FloatingActionButton>(R.id.fab_consulta)
        var livro:Livro = Livro("","")

        btnCadastrar.setOnClickListener {
            val nome = edtNomeL.text.toString()
            val autor = edtAutorL.text.toString()
            livro = Livro(nome,autor)

            val builder = AlertDialog.Builder(this) //Mostra mensagem
            builder.setTitle("Sucesso")
            builder.setMessage("Cadastro Realizado")
            val dialog = builder.create()
            dialog.show()
            edtNomeL.text.clear()
            edtAutorL.text.clear()

        }

        fabConsulta.setOnClickListener {
            val intent = Intent(this, LivroActivity::class.java)
            intent.putExtra("livro",livro.toString())
            startActivity(intent)
        }



    }
}