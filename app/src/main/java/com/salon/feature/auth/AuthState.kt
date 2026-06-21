package com.salon.feature.auth

data class AuthState(
    val phone: String = "",
    val otp: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val name: String = "",

    val isLoading: Boolean = false,

    val isLoggedIn: Boolean = false,

    val errorMessage: String? = null
)