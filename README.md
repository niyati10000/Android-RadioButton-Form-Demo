# Android RadioButton & RadioGroup Implementation

This project is a technical demonstration of input handling in Android, specifically focusing on the `RadioButton` and `RadioGroup` components. The application functions as a customizable demographic form that captures mutually exclusive user choices and aggregates the data into a summary output.

## Project Overview

The primary objective of this application is to illustrate two distinct methods of handling radio button events:
1.  **Direct Event Handling:** Managing individual RadioButtons using `OnClickListener` to enforce manual exclusion logic.
2.  **Grouped Event Handling:** Utilizing `RadioGroup.OnCheckedChangeListener` to automatically manage mutually exclusive states within a container.

## Functional Description

The user interface allows for the selection of three specific data points:
* **Entity Type:** A selection between "Human" or "Robot" (implemented as standalone buttons).
* **Gender Identity:** A selection between "Male", "Female", or "Prefer not to say" (implemented within a RadioGroup).
* **Blood Type:** A selection between positive (+ve) or negative (-ve) blood groups (implemented within a RadioGroup).

### Key Features
* **Real-time State Capture:** Selection data is captured immediately upon user interaction using listeners.
* **Data Aggregation:** The "Submit" function concatenates all selected strings into a single sentence structure displayed in a TextView.
* **State Reset:** The "Clear" function programmatically unchecks all selections and resets internal string variables, returning the form to its initial state.

## Technical Implementation

### Logic Architecture (`MainActivity.java`)
The application uses a hybrid approach to input handling:
* **Standalone Logic:** The "Human/Robot" selection uses individual `OnClickListener` implementations where selecting one button programmatically unchecks the other (`r2.setChecked(false)`).
* **Group Logic:** The Gender and Blood Group sections utilize `RadioGroup`. This is the standard Android approach for mutually exclusive options, as the `RadioGroup` container automatically handles the unchecking of sibling buttons.

### UI Architecture (`activity_main.xml`)
The layout is built using `ConstraintLayout` to position elements relative to the parent container. The interface is text-driven, relying on Android String Resources (`strings.xml`) for all labels, ensuring the form is easily localizable and customizable.

## Customization

This project is designed as a template. To modify the form for different use cases (e.g., a survey or quiz):
1.  **Modify Labels:** Edit `res/values/strings.xml` to change the questions and answers.
2.  **Update Logic:** In `MainActivity.java`, ensure the `s1` through `s6` variables map to your new string resources.

## Installation and Execution

1.  Clone the repository to your local machine.
2.  Open the project in Android Studio.
3.  Sync the project with Gradle files.
4.  Run the application on an Android Emulator or physical device (Minimum SDK 24).
