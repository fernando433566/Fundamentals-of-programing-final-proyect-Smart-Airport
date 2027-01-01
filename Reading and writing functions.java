package src;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.PrintWriter;
import java.io.IOException;
public class Read/Write-Functions {
		public static void writePassengers (String passengersData[][], int passengerMatrixIndex, int numberOfDataToSaveForPasengers) {
			/* This function stores a line of a matrix into a csv
			 * passengerMatrixIndex is the number of the row where are going to store, for example, passenger 5 should get the passengerMatrixIndex 4 if they are stored in order
			 * passengersData[][] is the matrix used to store the data inside the CSV, it requires passengerMatrixIndex to locate the line stored
			 * numberOfDataToSaveForPasengers is the amount of colums the matrix has
			 */ 
			try {
				BufferedWriter bw = new BufferedWriter(new FileWriter ("passengers-data.csv", true));
				PrintWriter pw = new PrintWriter (bw);
				String line = passengersData[passengerMatrixIndex][0] + ";";
				for (int i = 1; i<numberOfDataToSaveForPasengers;i++) {
					line += passengersData[passengerMatrixIndex][i] + ";";
					if (passengersData[passengerMatrixIndex][i] == "null" || passengersData[passengerMatrixIndex][i] == ""|| passengersData[passengerMatrixIndex][i] == null) {
						System.out.println("Encountered empty data at position"+ "["+ passengerMatrixIndex +"]" + "["+ i +"]"+", continuing anyways");
					}
			}
			pw.println(line);
			pw.close();
		}catch(IOException e) {
			System.out.println("Error in writing fligth file: " + e);
		}
		}
		public static void writeFligth (String fligthData [][], int fligthrMatrixIndex, int numberOfDataToSaveForFlight) {
			//same as the previous function
			try {
				BufferedWriter bw = new BufferedWriter(new FileWriter ("fligth-data.csv", true));
				PrintWriter pw = new PrintWriter (bw);
				String line = fligthData[fligthrMatrixIndex][0] + ";";
				for (int i = 1; i<numberOfDataToSaveForFlight;i++) {
						line += fligthData[fligthrMatrixIndex][i] + ";";
						if (fligthData[fligthrMatrixIndex][i] == "null" || fligthData[fligthrMatrixIndex][i] == ""|| fligthData[fligthrMatrixIndex][i] == null) {
							System.out.println("Encountered empty data at position"+ "["+ fligthrMatrixIndex +"]" + "["+ i +"]"+", continuing anyways");
						}
				}
				pw.println(line);
				pw.close();
			}catch(IOException e) {
				System.out.println("Error in writing fligth file: " + e);
			}
		}
		public static String[] returnPassengers(String info,int numberOfDataToSaveForPasengers) {
			/*This function gives an array containing the row where the info searched is located
			 * String info is the data you want to search
			 * numberOfDataToSaveForPasengers is the amount of colums the matrix has, as the other functions
			 */
			Boolean found = false;
			String[] data = new String [numberOfDataToSaveForPasengers];
			try {
				File passengersData = new File ("passengers-data.csv");
				Scanner s = new Scanner (passengersData);
				while (s.hasNextLine()&&!found) {
					String[] searching = s.nextLine().split(";");
					for (int i = 0; i < numberOfDataToSaveForPasengers; i++) { //search for the value of info
						if (info.equals(searching[i])) {
							for (int j = 0; j < numberOfDataToSaveForPasengers; j++) { //writes everything to data
								data [j] = searching [j];
								found = true;
								}
							}
						}
					}
				s.close();
			} catch (Exception e) {
			    System.out.println("Error in reading the passenger file: " + e);
			}
			return data;
		}
		public static String[] returnFligth(String info,int numberOfDataToSaveForFlight) {
			//same as the previous function
			Boolean found = false;
			String[] data = new String [numberOfDataToSaveForFlight];
			try {
				File passengersData = new File ("fligth-data.csv");
				Scanner s = new Scanner (passengersData);
				while (s.hasNextLine()&&!found) {
					String[] searching = s.nextLine().split(";");
					for (int i = 0; i < numberOfDataToSaveForFlight; i++) {
						if (info.equals(searching[i])) {
							for (int j = 0; j < numberOfDataToSaveForFlight; j++) {
								data [j] = searching [j];
								found = true;
								}
							}
						}
					}
				s.close();
			} catch (Exception e) {
			    System.out.println("Error in reading the passenger file: " + e);
			}
			return data;
		}
	public static void main(String[] args) {

	}

}
