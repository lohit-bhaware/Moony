# Moony

Moony is a Kotlin-based Android healthcare application built for both **patients** and **doctors**. It enables patients to find specialists, upload prescriptions, book appointments prioritized by symptom severity, and track personal health metrics, while giving doctors a prioritized patient queue, rating tools, and instant UPI QR fee generation.

---

## Features

- **Role-Based Authentication**: Two-step sign-up and sign-in backed by Firebase Authentication, supporting both **Patient** and **Doctor** accounts (with medical specialization selection for doctors) plus password reset.
- **Doctor Discovery & Filtering**: Browse registered doctors on the home screen, filter by specialization chips, or search by name, email, or phone number.
- **Priority-Based Appointment Booking**: Patients select a date, condition/disease, pain level (`Severe Pain`, `Mild Pain`, `No Pain`), and time slot. Appointments are scored using condition severity, pain level, and time-of-day weight rather than strict first-come, first-served.
- **Patient Queue & Ratings**: Doctors can view daily patient queues sorted by priority score, open each patient's uploaded prescription, and submit patient ratings after appointments. Patients with a rating below `3.0` must submit a dispute before booking new appointments.
- **Prescription Upload**: Patients upload their latest PDF prescription to Firebase Storage, making it accessible to doctors during appointments.
- **Health Statistics**: Track health metrics (such as blood pressure, fasting/PP sugar, and cholesterol) with min/max summaries and sparkline charts.
- **UPI QR Generator**: Generate UPI payment QR codes (`upi://pay?...`) using ZXing, with the generated URI stored encrypted locally.

---

## Tech Stack

- **Language**: Kotlin (`1.8.10`) & Java (AES encryption helper)
- **Android SDK**: `minSdk 23`, `targetSdk 33`, `compileSdk 33`
- **Architecture**: MVVM (`AndroidViewModel`, `ViewModelFactory`, `LiveData`, `ViewBinding`, Jetpack Navigation Component with Safe Args)
- **Asynchronous Processing**: Kotlin Coroutines (`1.6.4`)
- **Backend (Firebase BOM `30.3.2`)**:
  - Firebase Authentication (Email/Password)
  - Firebase Realtime Database
  - Firebase Storage
  - Firebase Analytics
- **UI & Utilities**:
  - Material Components (`1.6.1`)
  - Lottie (`5.2.0`)
  - SparkLineLayout (`1.0.1`)
  - SlideToAct (`0.9.0`)
  - ZXing (`3.4.1` / `zxing-android-embedded:4.3.0`)
  - Dexter (`6.2.3`)
  - Gson (`2.10.1`)
  - AndroidX Security Crypto (`1.0.0`)

---

## Project Structure

```text
app/src/main/java/com/lohit_co/medify/
├── base/                  # BaseViewModel & ViewModelFactory
├── model/                 # User, DoctorAppointment, PatientAppointment, Statistics, Summary, SettingsItem
├── ui/
│   ├── adapter/           # RecyclerView adapters (doctors, appointments, patient queue, stats, settings)
│   ├── auth/              # SignIn, 2-step SignUp, ForgotPassword
│   ├── custom_views/      # CustomButton, CustomEditText, CustomSpinnerEditText, CustomSearchSpinnerDialog
│   ├── introduction/      # Splashscreen
│   ├── mainFragments/     # Home & booking flow, MyAppointment & PatientQueue, Statistics, Settings/UPI/Prescription
│   ├── profile/           # ProfileActivity & EditProfileActivity
│   └── HomeActivity.kt    # Main host activity with BottomNavigationView
└── utils/                 # Constants, Validators, DateTimeExtension, Encryption, SharedPreferences helpers
```

---

## Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/lohit-bhaware/Moony.git
   ```
2. **Open in Android Studio**
   - Open the root folder in Android Studio and let Gradle sync.
3. **Connect your Firebase project**
   - In the [Firebase Console](https://console.firebase.google.com/), create a new project.
   - Enable **Authentication** (**Email/Password**), **Realtime Database**, and **Storage**.
   - Register an Android app with package name `com.lohit_co.medify` (matching `applicationId` in `app/build.gradle`).
   - Download your `google-services.json` and place it in `app/google-services.json`. *(This file is listed in `.gitignore` so your credentials are not committed.)*
4. **Build & Run**
   - Run **Build → Clean Project** and launch on an Android emulator or physical device (API 23+).

---

## Testing

Unit tests are located in `app/src/test/java/com/lohit_co/medify/` (including email/phone validation and country-code helpers). Run them with:

```bash
./gradlew test
```

---

## License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.
