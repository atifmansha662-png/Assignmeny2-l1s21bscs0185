package com.example.userpreferencesapp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProfileViewFragment : Fragment() {

    private lateinit var textViewUsername: TextView
    private lateinit var textViewEmail: TextView
    private lateinit var textViewPassword: TextView
    private lateinit var textViewTheme: TextView
    private lateinit var textViewNotifications: TextView
    private lateinit var textViewNoData: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile_view, container, false)

        textViewUsername = view.findViewById(R.id.textViewUsername)
        textViewEmail = view.findViewById(R.id.textViewEmail)
        textViewPassword = view.findViewById(R.id.textViewPassword)
        textViewTheme = view.findViewById(R.id.textViewTheme)
        textViewNotifications = view.findViewById(R.id.textViewNotifications)
        textViewNoData = view.findViewById(R.id.textViewNoData)

        loadPreferences()

        return view
    }

    override fun onResume() {
        super.onResume()
        loadPreferences()
    }

    private fun loadPreferences() {
        val sharedPreferences = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)

        val username = sharedPreferences.getString("username", "")
        val email = sharedPreferences.getString("email", "")
        val password = sharedPreferences.getString("password", "")
        val theme = sharedPreferences.getString("theme", "")
        val notifications = sharedPreferences.getBoolean("notifications", true)

        if (username.isNullOrEmpty() && email.isNullOrEmpty()) {
            textViewNoData.visibility = View.VISIBLE
            textViewUsername.visibility = View.GONE
            textViewEmail.visibility = View.GONE
            textViewPassword.visibility = View.GONE
            textViewTheme.visibility = View.GONE
            textViewNotifications.visibility = View.GONE
        } else {
            textViewNoData.visibility = View.GONE
            textViewUsername.visibility = View.VISIBLE
            textViewEmail.visibility = View.VISIBLE
            textViewPassword.visibility = View.VISIBLE
            textViewTheme.visibility = View.VISIBLE
            textViewNotifications.visibility = View.VISIBLE

            textViewUsername.text = "Username: $username"
            textViewEmail.text = "Email: $email"
            
            val maskedPassword = "*".repeat(password?.length ?: 0)
            textViewPassword.text = "Password: $maskedPassword"
            
            textViewTheme.text = "Theme: $theme"
            textViewNotifications.text = "Notifications: ${if (notifications) "Enabled" else "Disabled"}"
        }
    }
}
