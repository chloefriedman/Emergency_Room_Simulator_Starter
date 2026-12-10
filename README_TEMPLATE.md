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
A priority queue does not follow a first in first out structure like a regular queue, but rather, it keeps the smallest element (by biggest medical priority equaling 1 in this case) at the front. To select a patient and remove it from the queue, the method PriorityQueue.poll() takes the highest priority patient because they have the lowest priority number in the line. 

If there are no unarrived patients or waiting patients, the clock jumps to the next arrival. The 
patients whose time is no later than the current clock time should be enqueued, and the highest
priority waiting patient is then removed from the list. The clock advances by the treatment duration. This repeats until there are no more arrivals and waiting patients. New patients can surpass patients that have been waiting if their priority is higher.

During an active treatment, arrivals are added to the priority queue but are not seen until the treatment has finished. 

## Testing
Describe at least THREE tests you performed and their expected/actual results. Include a tie, a higher-priority arrival during treatment, and an idle period.

## Extension
Describe the extension you designed and implemented. Explain how to test it and why it is a substantial addition. You may edit provided support classes or create additional files for the extension.

## Sources and academic integrity
List any permitted outside resources used (URLs, documentation, etc.). The supplied starter code is allowed; AI-generated code and previously completed projects are not permitted.
https://docs.oracle.com/javase/8/docs/api/java/util/PriorityQueue.html -> information about
PriorityQueue ADT interface and overall how it works
