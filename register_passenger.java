import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.util.Scanner;







//THIS COODE ASSUMES STUFF LIKE PASSES AND PASSPORTS HAVE BEEN VALIDATED AND THE TICKET WAS ALREADY BOUGHT.



//Code is still very much incomplete. 


public class registerPassenger {



    public static String findID() {
        File f = new File("passengers-data.csv");
		try {
			Scanner reader = new Scanner (f); 
			while (reader.hasNextLine()) {
				String thisLine = reader.nextLine();
				String[] values = thisLine.split(",");
				int passengerID = values[0] + 1;
				} 
            reader.close();
		} catch(FileNotFoundException e) {
			System.out.println("Error opening the file:" + e.getMessage());
		}

        return (passengerID);
    }



    public static void savePassenger(int passengerID, String name, int flightID, String priorityGroup, boolean oversizedLuggage) {
     try {
			FileWriter writer = new FileWriter("passengers-data.csv", true);
			writer.append(
                    passengerID+","+
					name+","+
					flightID+","+
                    priorityGroup+","+
                    oversizedLuggage+"\n"
						);
			writer.close();
		} catch (IOException e) {
			System.out.println("Error on adding passenger:"+e.getMessage());
		}
	}

    public static void main(String[] args) {
        int passengerID;
        String name;
        int flightID;
        String priorityGroup;
        double luggageWeight;
        boolean oversizedLuggage;
        Scanner sc = new Scanner(System.in);

        

       
//      These manual enterings of data may get swapped out depending on how we do things in the future.
//      Like, we could have a system to properly insert a passport and validate it and add to like a ticket.txt or something,
//      but for now I'll keep it like this.
        System.out.println("Enter full passenger name.");
        name = sc.nextLine();

        passengerID = findID();

//      Hiba's part with managing flights must be done before I can properly add flightID to each passenger

        System.out.println("Insert the weight of your luggage in kg");
        luggageWeight = sc.nextDouble();
        if(luggageWeight > 50) {
            oversizedLuggage = true;
        }

        System.out.println("Enter your age.");
        int age = sc.nextInt();
        if (age<12 || age>60) {
            priorityGroup = "Priority Boarding";
        } else {
            System.out.println("Are you pregnant? (y/n)" );
            char answer = next();
            if (answer == y) {
                priorityGroup = "Priority Boarding";
            } else {
                do {
                    System.out.println("Enter your priority group (1 to 5).");
                    priorityGroup = sc.next();
                } while (priorityGroup != "1" && priorityGroup != "2" && priorityGroup != "3" && priorityGroup != "4" && priorityGroup != "5");
                
            }
        }

        savePassenger(passengerID, name, flightID, priorityGroup, oversizedLuggage);

    }   

}