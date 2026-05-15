Namma-Shaale (ನಮ್ಮ ಶಾಲೆ) is an Android-based Inventory Management and Digital Asset Auditing System designed specifically for government schools.

The application helps school administrators and teachers digitally manage physical assets such as furniture, electronics, lab equipment, and books while tracking their condition, maintenance history, and repair lifecycle.

Built using Kotlin, Jetpack Compose, Room Database, CameraX, and Google Gemini API, the app provides an offline-first, AI-powered solution for real-world school infrastructure challenges.

🚨 Problem Statement

Government schools still depend heavily on:

Manual stock registers
Paper-based repair tracking
Physical inspections
Unstructured documentation

This leads to:

Poor asset accountability
Delayed maintenance
Missing or damaged resources
No real-time visibility into infrastructure health
Increased administrative burden on teachers
💡 Solution

Namma-Shaale provides a centralized digital platform to:

✅ Register and manage school assets
✅ Track real-time asset condition
✅ Log issues with image evidence
✅ Monitor repair lifecycle
✅ Generate AI-powered audit reports
✅ Maintain complete offline functionality

✨ Key Features
📦 Asset Registration
Add/Edit/Delete assets
Store:
Asset Name
Category
Location
Quantity
Purchase Date
🟢 Condition Tracking

Color-coded health monitoring:

🟢 Green → Good Condition
🟡 Yellow → Needs Attention
🔴 Red → Damaged
🛠 Issue Logging
Report maintenance issues
Add severity level
Attach image evidence using CameraX
Timestamped issue records
🔄 Repair Lifecycle Tracking

Track issues through:

Pending → In Progress → Resolved
📊 Dashboard Analytics

View:

Total assets
Condition-wise breakdown
Pending maintenance issues
Critical alerts
🤖 AI Audit Report Generation

Integrated with Google Gemini API to generate:

Smart audit summaries
Maintenance insights
Inspection-ready reports
📱 Offline-First Architecture

Using Room Database, the app works fully offline — ideal for rural schools with limited internet access.

🧱 Tech Stack
Technology	Purpose
Kotlin	Android Development
Jetpack Compose	Modern UI Development
MVVM Architecture	Scalable App Structure
Room Database	Offline Local Storage
CameraX	Photo Capture
Gemini API	AI Audit Report Generation
Android SDK	Mobile Platform
Material Design 3	UI/UX
🏗 Architecture
UI Layer (Jetpack Compose)
        ↓
ViewModel Layer (MVVM)
        ↓
Repository Layer
        ↓
Room Database + Gemini API
📂 Project Modules
📦 app
 ┣ 📂 ui
 ┣ 📂 viewmodel
 ┣ 📂 repository
 ┣ 📂 database
 ┣ 📂 models
 ┣ 📂 camera
 ┣ 📂 ai
 ┗ 📂 utils
📸 Screens Included
Login / Onboarding
Dashboard
Asset Registration
Condition Monitoring
Issue Logging
AI Audit Report
Repair Tracking
🔐 Security Features
Secure API key handling
Local database protection
Admin-restricted operations
Biometric/PIN-ready architecture