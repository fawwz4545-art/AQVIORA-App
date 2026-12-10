package com.example.advisoryapp.model

data class UserProfile(
    val id: String,
    val fullName: String,
    val companyName: String,
    val email: String,
    val phone: String,
    val industry: String,
    val businessScale: String = "Menengah (UKM)",
    val role: String = "CLIENT"
)
