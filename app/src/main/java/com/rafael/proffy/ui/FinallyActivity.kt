package com.rafael.proffy.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.rafael.proffy.R
import com.rafael.proffy.ui.login.LoginActivity

class FinallyActivity : AppCompatActivity() {
    companion object {
        private const val EXTRA_TITLE = "finally_title"
        private const val EXTRA_SUBTITLE = "finally_subtitle"
        private const val EXTRA_BUTTON_TEXT = "finally_button_text"

        fun newIntent(context: Context, title: String, subtitle: String, buttonText: String): Intent {
            return Intent(context, FinallyActivity::class.java).apply {
                putExtra(EXTRA_TITLE, title)
                putExtra(EXTRA_SUBTITLE, subtitle)
                putExtra(EXTRA_BUTTON_TEXT, buttonText)

                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_finally)

        val title = intent.getStringExtra(EXTRA_TITLE)
        val subtitle = intent.getStringExtra(EXTRA_SUBTITLE)
        val buttonText = intent.getStringExtra(EXTRA_BUTTON_TEXT)

        val titleTextView: TextView = findViewById(R.id.finally_title)
        val subtitleTextView: TextView = findViewById(R.id.finally_subtitle)
        val button: Button = findViewById(R.id.finally_button)

        titleTextView.text = title ?: "Conclusão"
        subtitleTextView.text = subtitle ?: "Processo concluído com sucesso."
        button.text = buttonText ?: "Continuar"

        button.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }

}