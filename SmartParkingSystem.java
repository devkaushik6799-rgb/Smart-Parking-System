import java.util.*;   
import java.io.*;     
import java.time.*;   


class Vehicle implements Serializable {
    private String plateNumber;

    public Vehicle(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getPlateNumber() {
        return plateNumber;
    }
}


public class SmartParkingSystem {
   
    private static Map<Integer, Vehicle> parkingMap = new HashMap<>();
    private static Map<Integer, LocalDateTime> timeMap = new HashMap<>();
    
   
    private static final int MAX_SLOTS = 10; 
    private static final double HOURLY_RATE = 20.0; 
    private static final String DATA_FILE = "parking_data.txt"; 

    public static void main(String[] args) {
        
        loadData(); 
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("======================================");
        System.out.println("   WELCOME TO SMART PARKING SYSTEM    ");
        System.out.println("======================================");

        while (true) {
            System.out.println("\n1. Park Vehicle");
            System.out.println("2. Exit & Pay Bill");
            System.out.println("3. View Parking Map");
            System.out.println("4. Save & Quit");
            System.out.print("Select Option: ");
            
          
            if (!scanner.hasNextInt()) {
                System.out.println("❌ Invalid input! Please enter a number (1-4).");
                scanner.next(); // Clear the bad input
                continue;
            }

            int choice = scanner.nextInt();
            
            if (choice == 1) {
                parkVehicle(scanner);
            } else if (choice == 2) {
                exitVehicle(scanner);
            } else if (choice == 3) {
                showStatus();
            } else if (choice == 4) {
                saveData(); // Write current status to parking_data.txt
                System.out.println("✅ Data saved. System shutting down...");
                break;
            } else {
                System.out.println("⚠️ Please choose a valid option (1-4).");
            }
        }
        scanner.close();
    }



    private static void parkVehicle(Scanner sc) {
        System.out.print("Enter Slot Number (1-10): ");
        int slot = sc.nextInt();
        
      
        if (slot < 1 || slot > MAX_SLOTS) {
            System.out.println("❌ Invalid Slot! Use 1 to 10.");
            return;
        }
        if (parkingMap.containsKey(slot)) {
            System.out.println("❌ Slot " + slot + " is already occupied!");
            return;
        }

        System.out.print("Enter Vehicle Plate Number: ");
        String plate = sc.next();
        
       
        parkingMap.put(slot, new Vehicle(plate)); 
        timeMap.put(slot, LocalDateTime.now());   
        System.out.println("✅ Successfully parked in Slot " + slot);
    }

    private static void exitVehicle(Scanner sc) {
        System.out.print("Enter Slot Number to vacate: ");
        int slot = sc.nextInt();

        if (!parkingMap.containsKey(slot)) {
            System.out.println("❌ Error: No vehicle is parked in Slot " + slot);
            return;
        }

        LocalDateTime entryTime = timeMap.get(slot);
        LocalDateTime exitTime = LocalDateTime.now();
        Duration duration = Duration.between(entryTime, exitTime);
    
        long hours = Math.max(1, duration.toHours());
        double totalFee = hours * HOURLY_RATE;

        System.out.println("\n--- RECEIPT ---");
        System.out.println("Vehicle: " + parkingMap.get(slot).getPlateNumber());
        System.out.println("Duration: " + hours + " hour(s)");
        System.out.println("Total Fee: $" + totalFee);
        System.out.println("----------------");

      
        parkingMap.remove(slot);
        timeMap.remove(slot);
    }

    private static void showStatus() {
        System.out.println("\n--- CURRENT PARKING STATUS ---");
        for (int i = 1; i <= MAX_SLOTS; i++) {
            if (parkingMap.containsKey(i)) {
                System.out.println("Slot " + i + " : [" + parkingMap.get(i).getPlateNumber() + "]");
            } else {
                System.out.println("Slot " + i + " : [ AVAILABLE ]");
            }
        }
    }


    private static void saveData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            for (Integer slot : parkingMap.keySet()) {
                // Save as: slot,plateNumber,entryTime
                writer.println(slot + "," + parkingMap.get(slot).getPlateNumber() + "," + timeMap.get(slot));
            }
        } catch (IOException e) {
            System.err.println("❌ Could not save data: " + e.getMessage());
        }
    }

    private static void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return; // If it's the first time running, there is no file to load.

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");
                
                if (parts.length == 3) {
                    int slot = Integer.parseInt(parts[0]);
                    String plate = parts[1];
                    LocalDateTime time = LocalDateTime.parse(parts[2]);

                    parkingMap.put(slot, new Vehicle(plate));
                    timeMap.put(slot, time);
                }
            }
        } catch (Exception e) {
            System.out.println("ℹ️ Fresh start: No previous records found.");
        }
    }
}