package com.example.prak19

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.prak19.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val msg = intent.getStringExtra("message")
        val user = intent.getParcelableExtra<User>("user")

        binding.textReceived.text = when {
            msg != null -> "Получено сообщение: $msg"
            user != null -> "Получен объект: ${user.name}, возраст: ${user.age}"
            else -> "Нет полученных данных"
        }

        binding.btnReturnResult.setOnClickListener {
            val data = Intent()
            data.putExtra("result_text", "Привет, результат передан!")
            setResult(Activity.RESULT_OK, data)
            finish()
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}