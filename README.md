Project Title: Task Manager Application
Course: Mobile Application Development

Assignment: 03 - Mini Project


1. App Description

The Task Manager is a functional Android application designed to help users organize their daily activities. It allows users to create tasks with titles and descriptions, view them in a structured list, and mark them as completed when required. The app focuses on a clean user interface while ensuring that all user data is saved locally on the device.

2. Core Features

Add tasks: Users can input a task title and description via a custom dialog box.

View tasks: All tasks are displayed in a RecyclerView, which is efficient for long lists than a standard scroll view.

Mark as completed: Users can toggle a checkbox to mark a task as done. Completed tasks are visible after restarting the app.

Data persistence: All tasks and their "completed" status are stored in a local Room SQLite database, ensuring data remains available even after the app is closed or the device is restarted.

3. Design Choices & Architecture

Architecture: The app follows the recommended Android architecture patterns by separating concerns into data (Room Entities/DAO), ui (Adapters/Activity), and viewmodel packages.

UI polish: Used material design principles with appropriate margins and padding (dp) and scalable text sizes (sp) to ensure the app is accessible.

4. Secure Coding Practices

Input validation: The app performs a blank check on task titles before saving to the database. If the title is empty, a Toast message warns the user. This prevents data corruption and ensures only valid information is stored.

Secure local storage: No sensitive data is hard-coded into the source files. By using the Room Persistence Library, data is stored in the application's private internal storage, which is sandboxed and inaccessible to other apps on the device.

5. State Management

ViewModel usage: Used the ViewModel class to store and manage UI-related data. This ensures that the app's logic remains separated from the MainActivity.

UI state preservation: The app uses LiveData to observe changes in the database. When a user marks a task as completed, the state is immediately updated in the database and reflected in the UI, valid when the app restarts.

6. Screenshots

![Main Screen](D:\TaskManager\screenshots\taskmanager1.jpeg)

![Completed Task](D:\TaskManager\screenshots\taskmanager2.jpeg)

![Add Task Dialog](D:\TaskManager\screenshots\taskmanager3.jpeg)

