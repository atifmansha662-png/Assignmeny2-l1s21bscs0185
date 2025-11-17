package com.example.userpreferencesapp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Switch
import android.widget.Toast
import androidx.fragment.app.Fragment

class UserSettingsFragment : Fragment() {

    private lateinit var editTextUsername: EditText
    private lateinit var editTextEmail: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var radioGroupTheme: RadioGroup
    private lateinit var switchNotifications: Switch
    private lateinit var buttonSave: Button
    private lateinit var buttonReset: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_user_settings, container, false)

        editTextUsername = view.findViewById(R.id.editTextUsername)
        editTextEmail = view.findViewById(R.id.editTextEmail)
        editTextPassword = view.findViewById(R.id.editTextPassword)
        radioGroupTheme = view.findViewById(R.id.radioGroupTheme)
        switchNotifications = view.findViewById(R.id.switchNotifications)
        buttonSave = view.findViewById(R.id.buttonSave)
        buttonReset = view.findViewById(R.id.buttonReset)

        loadPreferences()

        buttonSave.setOnClickListener {
            savePreferences()
        }

        buttonReset.setOnClickListener {
            resetPreferences()
        }

        return view
    }

    private fun savePreferences() {
        val username = editTextUsername.text.toString().trim()
        val email = editTextEmail.text.toString().trim()
        val password = editTextPassword.text.toString().trim()

        if (username.isEmpty()) {
            Toast.makeText(requireContext(), "Username cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }

        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(requireContext(), "Please enter a valid email", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isEmpty() || password.length < 6) {
            Toast.makeText(requireContext(), "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedThemeId = radioGroupTheme.checkedRadioButtonId
        val themeColor = if (selectedThemeId != -1) {
            view?.findViewById<RadioButton>(selectedThemeId)?.text.toString()
        } else {
            "Light"
        }

        val notificationsEnabled = switchNotifications.isChecked

        val sharedPreferences = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()

        editor.putString("username", username)
        editor.putString("email", email)
        editor.putString("password", password)
        editor.putString("theme", themeColor)
        editor.putBoolean("notifications", notificationsEnabled)
        editor.apply()

        Toast.makeText(requireContext(), "Preferences saved successfully!", Toast.LENGTH_SHORT).show()
    }

    private fun loadPreferences() {
        val sharedPreferences = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)

        val username = sharedPreferences.getString("username", "")
        val email = sharedPreferences.getString("email", "")
        val password = sharedPreferences.getString("password", "")
        val theme = sharedPreferences.getString("theme", "Light")
        val notifications = sharedPreferences.getBoolean("notifications", true)

        editTextUsername.setText(username)
        editTextEmail.setText(email)
        editTextPassword.setText(password)
        switchNotifications.isChecked = notifications

        when (theme) {
            "Light" -> radioGroupTheme.check(R.id.radioButtonLight)
            "Dark" -> radioGroupTheme.check(R.id.radioButtonDark)
            "Blue" -> radioGroupTheme.check(R.id.radioButtonBlue)
        }
    }

    private fun resetPreferences() {
        val sharedPreferences = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.clear()
        editor.apply()

        editTextUsername.setText("")
        editTextEmail.setText("")
        editTextPassword.setText("")
        radioGroupTheme.check(R.id.radioButtonLight)
        switchNotifications.isChecked = true

        Toast.makeText(requireContext(), "Preferences reset successfully!", Toast.LENGTH_SHORT).show()
    }
}
