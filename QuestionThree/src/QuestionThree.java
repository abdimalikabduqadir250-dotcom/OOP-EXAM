import java.io.*;

// Patient class (this keyword example)
class Patient {
    private String patientID;
    private String allergyNotes;

    public Patient(String patientID, String allergyNotes) {
        this.patientID = patientID;
        this.allergyNotes = allergyNotes;
    }
}

// Static method example
class HealthUtil {
    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }
}

// Method Overloading example
class Report {
    void generateReport(String patientName) {
        System.out.println("Report for: " + patientName);
    }

    void generateReport(String patientName, String date) {
        System.out.println("Report for: " + patientName + " Date: " + date);
    }
}

public class MedicalFileReader {

    public static void main(String[] args) {

        File medicalLogFile = new File("medicalLog.txt");

        try {
            FileReader fr = new FileReader(medicalLogFile);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            fr.close();
        }
        catch(FileNotFoundException e) {
            System.out.println("File not found.");
        }
        catch(IOException e) {
            System.out.println("Error reading file.");
        }
        finally {
            System.out.println("File operation completed.");
        }
    }
}
