# Emergency Room Simulator — Semester 1 Project

## Student information
Name(s): Chloe Friedman
Project partner contribution (if applicable; describe each person’s specific work):
Both partners should be able to explain the full simulation.

## Running the program
Compile from the project folder: `javac *.java`
Run the default dataset: `java ERMain`
Run the small test dataset: `java ERMain data/patients_small.csv`

## How it works
Describe how `PriorityQueue` selects a patient, how you advance the clock, and how arrivals during an active treatment are handled.

A priority queue does not follow a traditional first-in, first-out structure like a regular queue, but rather, it keeps the highest-priority element, in this case the lowest priority number, at the front. When patients are added, the priority queue uses the compare method in Patient to keep high-priority patients (low numbers) at the front of the list, and break ties by ordering earlier arrivals before later arrivals, and then, if needed, by another tie-breaker of patient id. To select a patient and remove it from the queue, the method PriorityQueue.poll() takes the highest-priority patient because they have the lowest priority number in the line. 

If there are no unarrived patients or waiting patients, the clock jumps to the next arrival. The 
patients whose time is no later than the current clock time should be enqueued, and the highest
priority waiting patient is then removed from the list. The clock advances by the treatment duration. This repeats until there are no more arrivals and no waiting patients. New patients can surpass patients that have been waiting if their priority is higher.

During an active treatment, arrivals are added to the priority queue but are not seen until the treatment has finished. 

## Testing
Describe at least THREE tests you performed and their expected/actual results. Include a tie, a higher-priority arrival during treatment, and an idle period.
**BEFORE EXTENSION WAS IMPLEMENTED**
I used the patients, patients_small, patients_idle, and patients_empty files to test. 
The first time I ran patients, I got an infinite loop error. I was not utilizing nextArrivalIndex correctly. First off, I updated it in two places. Second, I wasn't using it to keep track of the patients that had an arrival time less than or equal to the current time. This made no patients print out. I changed the loop to check if nextArrivalIndex was less than arrivals .size (), which meant more patients hadn't arrived or there were more patients waiting to be treated. Then, it produced the correct output of a list of patients treated by urgency but still following logical arrival times by the clock.

One tie was in patients.csv when patients P04 and P05 arrived at 8:12 and 8:20 (respectively), and the previous patient had finished treatment at 8:20. Both P04 and P05 had urgency 2. Since P04 arrived earlier, they were treated first. Additionally, P06 had arrived at 8:20 with an urgency of 2 but was treated after P05 because of the ID (P05 is before P06).

During patient P07's treatment with urgency 4 from 9:01-9:13, patient P08 arrived at 9:05 with a 1 urgency. Their treatment started at 9:13, which shows the correct logic of never stopping an active treatment. 

An idle period is seen in patients_idle. Patient I01 finished treatment at 8:10. The next patient arrived at 9 o'clock. The highest-priority patient was treated at 9 with 0 wait minutes, showing that the idle period was not falsely counted as waiting minutes. 

## Extension
Describe the extension you designed and implemented. Explain how to test it and why it is a substantial addition. You may edit provided support classes or create additional files for the extension.

I created an EmergencyRoomExtension file, er main, and a tester file. I created an urgency bump-up. In this, if a patient has been waiting for longer than 45 minutes with an urgency of 3 or longer than an hour with an urgency of 4, their urgency is bumped up a level since their condition could have become more critical. I felt like 5 was too unserious and 1 was too serious to include in this. I loaded all of the patients into a list, found the patients that met this condition at the current waiting time, changed their info by creating a new patient object (since there are no modifiers in the patient class), cleared the waiting queue, and re-added all the updated patients from the original waiting list. This way, the queue would recompare the patient objects to account for the updated priorities. This is substantial because it further utilizes the priority queue- a data structure we have not fully learned about in class- and for the multistep implementation that took consideration and trial/error. 

To test it, I created a new patients file where a priority of 4 became a 3 and a 3 became a 2. These priorities were changed and the code correctly treated the patients while maintaining the other rules

## Sources and academic integrity
List any permitted outside resources used (URLs, documentation, etc.). The supplied starter code is allowed; AI-generated code and previously completed projects are not permitted.
https://docs.oracle.com/javase/8/docs/api/java/util/PriorityQueue.html -> information about
PriorityQueue ADT interface and overall how it works
