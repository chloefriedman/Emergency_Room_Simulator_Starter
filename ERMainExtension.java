import java.io.IOException;
import java.util.List;

/** PROVIDED: command-line entry point and file loading. */
public class ERMainExtension {
    public static void main(String[] args) {
        String file = args.length > 0 ? args[0] : "data/patients_extension.csv";
        try {
            List<Patient> arrivals = PatientFile.load(file);
            System.out.println("EMERGENCY ROOM SIMULATOR");
            System.out.println("Single doctor | no interruption of an active treatment");
            System.out.println("Priority 1 = highest urgency; priority 5 = lowest");
            System.out.println("Loaded " + arrivals.size() + " patients from " + file);
            System.out.println();

            List<TreatmentRecord> completed = EmergencyRoomSimulatorExtension.run(arrivals);
            EmergencyRoomSimulatorExtension.printReport(completed);
            EmergencyRoomSimulatorExtension.printSummary(completed);
        } catch (IOException e) {
            System.err.println("Unable to load input: " + e.getMessage());
        }
    }
}
