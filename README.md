# Student Counter App

Android app for Mobile Application Development (CS02310), Assignment 04, The University of Lahore.

## Objective

Build a small Android app that saves student records in Firebase Cloud Firestore. Every saved student gets a document ID in the format `Student-01`, `Student-02`, `Student-03` and so on. The app can also read the records back and show them in a list.

## Features

- Input screen with Student Name and Section fields and a Save Student button.
- Empty fields are rejected and the user sees an error message.
- Each student is stored in the `students` collection with the fields `name`, `section` and `number`.
- The ID counter is kept in Firestore (`counters/students`), so it keeps going after the app is closed and opened again.
- The counter only moves forward when the student document is written successfully.
- A View Students screen that lists the document ID, name and section of every saved student.
- Friendly messages for an empty collection and for read or write failures.

## How the counter works

The next number is stored in one document: `counters/students` with a field called `next`. When Save is pressed, a Firestore transaction reads `next`, builds the ID (for example `Student-04`), writes the student document and updates `next` to 5. Both writes happen together. If the transaction fails, for example because there is no internet, nothing is written and the counter stays where it was.

## Tools and technologies

- Android Studio
- Java and XML layouts
- Firebase Cloud Firestore
- Git and GitHub

## Setup steps

1. Clone the repository and open it in Android Studio.
2. Create a project in the [Firebase Console](https://console.firebase.google.com) and enable Cloud Firestore.
3. Add an Android app in Firebase with the package name `com.mudassar.studentcounter`.
4. Download your own `google-services.json` and place it inside the `app/` folder (`app/google-services.json`). A placeholder called `app/google-services.json.example` shows the expected shape. The real file is listed in `.gitignore` and is never committed.
5. Let Gradle sync, then run the app on an emulator or a phone with internet.

## Firestore rules

For development I used test mode rules. Test mode lets anyone read and write the database, so it is not suitable for a production app. Proper authentication and rules would be needed before a real release.

## Screenshots

| Input screen | Students list |
|---|---|
| ![Input screen](screenshots/input_screen.png) | ![Students list](screenshots/students_list.png) |

| Firestore students collection | Counter continuing after restart |
|---|---|
| ![Firestore](screenshots/firestore_students.png) | ![After restart](screenshots/after_restart.png) |

## Author

Mudassar Hussnain, Section 7-X, Roll No. 70147115
