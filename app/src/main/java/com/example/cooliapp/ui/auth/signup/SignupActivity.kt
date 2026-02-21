package com.example.cooliapp.ui.auth.signup

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.cooliapp.databinding.ActivitySignupBinding
import com.example.cooliapp.ui.auth.login.LoginActivity
import com.example.cooliapp.ui.home.HomeActivity
import com.example.cooliapp.viewmodel.SignupViewModel
import kotlinx.coroutines.launch

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding
    private val viewModel: SignupViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        binding.btnSignup.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            viewModel.signup(name, email, password)
        }

        binding.tvLoginLink.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.authState.collect { state ->
                    when (state) {
                        is SignupViewModel.AuthState.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                            binding.btnSignup.isEnabled = false
                        }
                        is SignupViewModel.AuthState.Success -> {
                            binding.progressBar.visibility = View.GONE
                            navigateToHome()
                        }
                        is SignupViewModel.AuthState.Error -> {
                            binding.progressBar.visibility = View.GONE
                            binding.btnSignup.isEnabled = true
                            binding.tvError.text = state.message
                            binding.tvError.visibility = View.VISIBLE
                            Toast.makeText(this@SignupActivity, state.message, Toast.LENGTH_LONG).show()
                        }
                        is SignupViewModel.AuthState.Idle -> {
                            binding.progressBar.visibility = View.GONE
                            binding.btnSignup.isEnabled = true
                            binding.tvError.visibility = View.GONE
                        }
                    }
                }
            }
        }
    }

    private fun navigateToHome() {
        val intent = Intent(this, HomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
