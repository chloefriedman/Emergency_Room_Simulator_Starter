import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/** Student implementation: event-driven, non-preemptive single-doctor simulator. */
public class EmergencyRoomSimulator {
    /**
     * The incoming list is sorted by ARRIVAL time (PatientFile handles this).
     * Return a list of completed treatments in the order they took place.
     */
    public static List<TreatmentRecord> run(List<Patient> arrivals) {
        PriorityQueue<Patient> waiting = new PriorityQueue<>();
        List<TreatmentRecord> completed = new ArrayList<>();
        int nextArrivalIndex = 0;
        int currentMinutes = arrivals.isEmpty() ? 0 : arrivals.get(0).getArrivalMinutes();
        //if arrivals is empty, sets clock to 0 (midnight) otherwise sets it to the arrival time
        //of the first patient

        // TODO 2: Complete the simulation.
        // Keep going while there are unarrived patients OR waiting patients.
        // If no one is waiting, jump the clock forward to the next arrival.
        // Add every patient whose arrival is <= currentMinutes to waiting.
        // Select ONE patient (highest urgency), record start/end, advance clock.
        // Treatments are NEVER interrupted by a later arrival.
        boolean treated = false;
        while(!waiting.isEmpty() || nextArrivalIndex < arrivals.size())
        {
            
            //prevent null exception for the last index in arrivals even though checked in big loop
            while(nextArrivalIndex < arrivals.size() && arrivals.get(nextArrivalIndex).getArrivalMinutes() <= currentMinutes)
            {
                waiting.add(arrivals.get(nextArrivalIndex));
                nextArrivalIndex++;
            }
            //removes highest priority patient, records their treatment record, and adds them to completed
            // then advances clock
            if(waiting.peek() != null)
            {
                Patient current = waiting.poll();
                TreatmentRecord currentsRecord = new TreatmentRecord(current, currentMinutes, (currentMinutes + current.getDurationMinutes()));
                completed.add(currentsRecord);
                currentMinutes += current.getDurationMinutes();
            }
            else
            {
                currentMinutes = arrivals.get(nextArrivalIndex).getArrivalMinutes();
            }
           
        }
        return completed;
    }

    /** Print each completed treatment in chronological treatment order.
     * Use the provided Patient.formatTime(int) to display HH:MM times. */
    public static void printReport(List<TreatmentRecord> completed) {
        // TODO 3: Times are integer minutes since midnight.
        // Patient.formatTime(...) already formats them for display.
        // TreatmentRecord.getWaitMinutes() already calculates waiting time.
        // For each treatment, show patient ID/name, urgency,
        // arrival time, treatment start/end, and minutes spent waiting.
        if(completed.size() == 0)
        {
            System.out.println("No patient history");
        }
        else
        {
            for(TreatmentRecord currRecord : completed)
            {
                Patient currPatient = currRecord.getPatient();
                System.out.println("Patient ID: " + currPatient.getId());
                System.out.println("Urgency/Priority: " + currPatient.getPriority());
                System.out.println("Arrival Time: " + Patient.formatTime(currPatient.getArrivalMinutes()));
                System.out.println("Treatment Start Time: " + Patient.formatTime(currRecord.getStartMinutes()));
                System.out.println("Treatment End Time: " + Patient.formatTime(currRecord.getEndMinutes()));
                System.out.println("Minutes spent waiting for treatment: " + currRecord.getWaitMinutes());
                System.out.println("---------------------------");
            }
        }

    }

    /** Print total treated, average wait (minutes), and longest wait (minutes). */
    public static void printSummary(List<TreatmentRecord> completed)
    {
        if(completed.size() == 0)
        {
            System.out.println("No patient statistics");
        }
        else
        {
            int longestTime = -20;
            int total = 0;
            for(TreatmentRecord current : completed)
            {
                if(current.getWaitMinutes() > longestTime)
                {
                    longestTime = current.getWaitMinutes();
                }
                total += current.getWaitMinutes();
            }
            System.out.println("Total patients treated: " + completed.size());
            System.out.println("Average wait time: " + (total/completed.size()) + " minutes");
            System.out.println("Longest waiting time: " + longestTime + " minutes");
        }
    }

}
