Android Login Application

This project implements a complete, multi-screen user authentication flow for an Android application using Java and XML layouts.

Key Features Implemented

Login Flow (MainActivity): Authenticates users against a simple, hardcoded username (user) and password (password123).

Registration Flow (RegistrationActivity): Allows new users to create an account (data is not persisted but validation is handled).

Forgot Password Flow (ForgotPasswordActivity & ResetPasswordActivity): Simulates the multi-step process for resetting a password.

Landing Page (LandingActivity): A confirmation screen shown upon successful login.

Navigation Flow

The application is structured around five activities:

Main Login Screen (MainActivity)

Login Button -> Landing Page (on success)

Register Link -> Registration Screen

Forgot Password Link -> Forgot Password Screen

Registration Screen (RegistrationActivity)

Register Button -> Returns to Main Login Screen (on success)

Forgot Password Screen (ForgotPasswordActivity)

Reset Password Button -> Reset Password Screen

Reset Password Screen (ResetPasswordActivity)

Reset Password Button -> Returns to Main Login Screen (on success)

Technology

Language: Java

UI: XML Layouts (ConstraintLayout)

IDE: Android Studio