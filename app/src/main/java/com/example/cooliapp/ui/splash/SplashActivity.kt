package com.example.cooliapp.ui.splash

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.cooliapp.R
import com.example.cooliapp.databinding.ActivitySplashBinding
import com.example.cooliapp.ui.auth.login.LoginActivity
import com.example.cooliapp.ui.home.HomeActivity
import com.example.cooliapp.viewmodel.SplashViewModel
import kotlinx.coroutines.launch

/**
 * SplashActivity: The launcher activity of the Cooli app.
 */
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val viewModel: SplashViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        binding.ivLogo.startAnimation(fadeIn)

        observeNavigation()
        viewModel.startSplashTimer()
    }

    private fun observeNavigation() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.navigationEvent.collect { state ->
                    when (state) {
                        is SplashViewModel.NavigationState.NavigateToHome -> {
                            navigateToNextActivity(HomeActivity::class.java)
                        }
                        is SplashViewModel.NavigationState.NavigateToLogin -> {
                            navigateToNextActivity(LoginActivity::class.java)
                        }
                        else -> { }
                    }
                }
            }
        }
    }

    private fun navigateToNextActivity(destination: Class<*>) {
        val intent = Intent(this, destination)
        startActivity(intent)
        finish()
    }
}
