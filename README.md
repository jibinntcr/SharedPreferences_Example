
# 📱 Student Enrollment App - SharedPreferences Demo

This project is a dedicated learning tool for **CS09: Software Development for Portable Devices**. It demonstrates the transition from temporary UI state to **persistent local storage** using the SharedPreferences framework.

## 🎓 Overview

In modern Android development, the system frequently recreates app screens during events like rotation or multitasking. Without persistence, user data is lost. This app, styled with **BITS Pilani colors**, provides a hands-on example of how to "remember" user information across app restarts.

### Key Learning Objectives

* Understand the difference between **UI State** (temporary) and **Preferences** (persistent).

* Implement the **Key-Value** storage pattern using the `SharedPreferences` API.

* Practice the **Write** (Editor) and **Read** (Getter) workflow.


## 🛠️ How it Works

Imagine the app has a **private notebook** (the `bits_student_prefs.xml` file) kept in a desk locker.

* **The Locker (Storage):** A secure area where only this app can write.

* **The Labels (Keys):** Specific tags like `"key_name"` used to identify which piece of data we are looking for.

* **The Pen (Editor):** You cannot write directly to the notebook; you must pick up a "pen" (`edit()`) to change the values.



## 📝 Persistence Workflow

### 1. Saving Data (The Write Action)

To save data, the app follows these three steps:

* **Open the Editor:** A `SharedPreferences.Editor` is created to allow modifications.

* **Put Data:** Values are placed into storage using specific keys (e.g., `putString`, `putBoolean`).


* **Apply:** The `apply()` method is called to save changes asynchronously in the background, ensuring the UI remains smooth.


### 2. Reading Data (The Load Action)

To retrieve data, we use the same keys created during the save process:

* **Same File, Same Keys:** The app opens the same file and looks for the specific labels.


* **Default Values:** We must provide a fallback value (like `"N/A"` or `false`) in case the app is being opened for the first time and no data exists yet.



## ⚠️ Important Limitations

While `SharedPreferences` is excellent for small settings, it has distinct drawbacks:

* **Manual Refresh:** Changing a value does not automatically update the screen; the UI must be refreshed manually.


* **Typo Risk:** Using a string key like `"key_name"` means a single typo will result in a failure to find the data.


* **Scalability:** It is not designed for large files (like PDFs) or complex lists.



## 🚀 How to Test the Demo

1. **Clone** the repository and open it in Android Studio.
2. **Run** the app on your emulator or device.
3. **Perform the Persistence Test:**
* Enter a name and toggle the "WILP Student" status.
* Click **SAVE DATA**.
* **Completely close/kill the app** from the recent apps menu.
* Reopen the app and click **READ SAVED DATA**.
* You will see the previous information is restored successfully!.




**Course:** CS09 - Software Development for Portable Devices

**Institution:** BITS Pilani (WILP)

**Lead:** SDPD Faculty Team 

