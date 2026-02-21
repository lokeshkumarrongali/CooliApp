package com.example.cooliapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cooliapp.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for SplashActivity.
 * Handles the splash screen delay and checks for user authentication state.
 */
class SplashViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _navigationEvent = MutableStateFlow<NavigationState>(NavigationState.Idle)
    val navigationEvent: StateFlow<NavigationState> = _navigationEvent

    sealed class NavigationState {
        object Idle : NavigationState()
        object NavigateToHome : NavigationState()
        object NavigateToLogin : NavigationState()
    }

    fun startSplashTimer() {
        viewModelScope.launch {
            delay(2000)
            val isLoggedIn = repository.isUserLoggedIn()
            if (isLoggedIn) {
                _navigationEvent.value = NavigationState.NavigateToHome
            } else {
                _navigationEvent.value = NavigationState.NavigateToLogin
            }
        }
    }
}
