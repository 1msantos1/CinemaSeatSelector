package lab2;

import java.util.Scanner; // need this to use scanners in program
public class TheaterSeatSeller 
{
	//constants for the size of the theater
	static final int NUM_ROWS = 12;
	static final int NUM_COLS = 14;
	// priceAvailable array tracks how many tickets of each price that are still
	//available. loc[0] is $10, loc[1] is $20, ..., loc[4] is $50
	//this variable must be initialized inside of the constructor
	int[] pricesAvailable = {0,0,0,0,0,0}; //6 ticket prices, 10,20,30,40,50,60
	//ticket prices, a value of 0 will represent a seat that has been sold
	int[][] seats = 
		{	{10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
			{10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
			{10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
			{10, 10, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 10, 10},
			{10, 10, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 10, 10},
			{10, 20, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 20, 10},
			{10, 20, 30, 30, 30, 40, 40, 40, 40, 30, 30, 30, 20, 10},
			{20, 20, 30, 30, 40, 40, 40, 40, 40, 40, 30, 30, 20, 20},
			{20, 30, 30, 40, 40, 40, 40, 40, 40, 40, 40, 30, 30, 20},
			{30, 30, 40, 50, 50, 50, 50, 50, 50, 50, 50, 40, 30, 30},
			{30, 40, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 40, 30},
			{40, 50, 50, 60, 60, 60, 60, 60, 60, 60, 60, 50, 50, 40}	};
	
	// constructor
	public TheaterSeatSeller() 
	{
		
		//****************HERE You must set the pricesAvailable[] array.
		//hint: Iterate over the seats[][] array
		//if the value in the seats array is 10, increment pricesAvailable[0];
		//if the value in seats[][] is 20, increment pricesAvailable[1]; ... etc
		//I do NOT want you to simply count by hand the number of each ticket 
		//in the seats array.  You need to loop through the seats array with
		//nested for loops, and update the pricesAvailable array 
		
		// There should be 54 $10 seats, 30 $20 seats, 30 $30 seats, 24 $40 seats, 22 $50 seats, and 8 $60 seats.
		// If that's not the case then something's wrong.
		
		for (int i = 0; i < NUM_ROWS; i++) // scan through rows
		{  
	        for (int j = 0; j < NUM_COLS; j++) // scan through columns
	        {  
	            int price = seats[i][j];
	            if (price == 10) 
	            {
	                pricesAvailable[0]++;
	                // if a $10 seat is found, increase the 1st element in the pricesAvailable array by one
	            } 
	            else if (price == 20) 
	            {
	                pricesAvailable[1]++;
	             // if a $20 seat is found, increase the 2nd element in the pricesAvailable array by one
	            } 
	            else if (price == 30) 
	            {
	                pricesAvailable[2]++;
	             // if a $30 seat is found, increase the 3rd element in the pricesAvailable array by one
	            } 
	            else if (price == 40) 
	            {
	                pricesAvailable[3]++;
	                // So on and so forth
	            } 
	            else if (price == 50) 
	            {
	                pricesAvailable[4]++;
	            } 
	            else if (price == 60) 
	            {
	                pricesAvailable[5]++;
	            }
	        }
	    }
		
	}
	
	/*a method to print the current seats array
	  a 0 represents an empty seat
	  ******************You must insert code into this method in order to 
	  ***********Also print the number of available tickets at each price */
	public void printSeats() 
	{
		
		// blank line
		System.out.println();
		// print spacer
		System.out.print("     ");
		// print column headings
		for(int i = 0; i<NUM_COLS; i++) 
		{
			System.out.printf("%5s", "[" + i + "]");
		}
		System.out.println(); // blank line
		// iterate over rows
		for (int i = 0; i< NUM_ROWS; i++) 
		{
			// print row heading
			System.out.printf("%5s", "[" + i + "]");
			// iterate over columns
			for(int j = 0; j<NUM_COLS; j++) 
			{
				System.out.printf("%5d", seats[i][j]);
			}
			System.out.println(); // blank line
		}
		
		// Print available tickets per price
				System.out.println("\nAvailable tickets by price:");
				System.out.println("$10: " + pricesAvailable[0]);
				System.out.println("$20: " + pricesAvailable[1]);
				System.out.println("$30: " + pricesAvailable[2]);
				System.out.println("$40: " + pricesAvailable[3]);
				System.out.println("$50: " + pricesAvailable[4]);
				System.out.println("$60: " + pricesAvailable[5]);
		
	}
	
	/* Method to search the array for the first element equal to parameter price
	  return true if a seat is found, otherwise return false
	  replace the found seat with a value of 0 to indicate that it is no longer
	  for sale
	  don't forget that you must also update the pricesAvailable[] array when
	  you successfully sell a seat */
	
	public boolean getByPrice(int price) 
	{
		
		for (int i = 0; i < seats.length; i++) // search through rows of the seats array
		{
			for (int j = 0; j < seats[i].length; j++) // search through columns of the seat array
			{
				if (seats[i][j] == price) 
				{
					seats[i][j] = 0; // Mark seat as sold
					
					// Update pricesAvailable array
					if (price == 10) 
					{
						pricesAvailable[0]--;
						// if a $10 seat was sold, decrease the 1st element in the pricesAvailable array by 1
					} 
					else if (price == 20) 
					{
						pricesAvailable[1]--;
						// if a $20 seat was sold, decrease the 2nd element in the pricesAvailable array by 1
					} 
					else if (price == 30) 
					{
						pricesAvailable[2]--;
						// if a $30 seat was sold, decrease the 3rd element in the pricesAvailable array by 1
					} 
					else if (price == 40) 
					{
						pricesAvailable[3]--;
						// I'm sure you get the point
					} 
					else if (price == 50) 
					{
						pricesAvailable[4]--;
					} 
					else if (price == 60) 
					{
						pricesAvailable[5]--;
					}
					return true; // Seat's found & sold
				}
			}
		}
		return false; // No seat at the specified price was found/user entered invalid price
		
	}
	
	/* Method to sell a ticket based on the location given by parameters row, col
	   Method returns true if the seat is available, and sets that seat location to
	   0 to indicate the seat is no longer available. This method should also check that parameters row, col are within
	   the valid range of indices for the seats[][] array otherwise the method returns false to indicate the specified seat was not 
	   available. Don't forget that you must also update the pricesAvailable[] array when you successfully sell a seat */
	
	public boolean getByLoc(int row, int col) 
	{
		
		if (row >= 0 && row < NUM_ROWS && col >= 0 && col < NUM_COLS) // Are row and col within valid range?
		{
			int price = seats[row][col];
			if (price != 0) // if seat's available
			{
				seats[row][col] = 0; // Mark seat as sold
				// This if-else-if block updates the pricesAvailable array
				if (price == 10) 
				{
					pricesAvailable[0]--;
					// if a $10 seat was sold, decrease the 1st element in the pricesAvailable array by 1
				} 
				else if (price == 20) 
				{
					pricesAvailable[1]--;
					// if a $20 seat was sold, decrease the 2nd element in the pricesAvailable array by 1
				} 
				else if (price == 30) 
				{
					pricesAvailable[2]--;
					// if a $30 seat was sold, decrease the 3rd element in the pricesAvailable array by 1
				} 
				else if (price == 40) 
				{
					pricesAvailable[3]--;
					// yada yada yada I'm sure you get the point
				} 
				else if (price == 50) 
				{
					pricesAvailable[4]--;
				} 
				else if (price == 60) 
				{
					pricesAvailable[5]--;
				}
				return true; // Seat at the specified location was found and sold
			}
		}
		return false; // Invalid location/seat already sold
		
	}
	
	/* Method that runs our seat selling simulation.  You do NOT need to modify this
	   method.  However, you should make sure you understand this method.
	   In future assignments you will have to create menu options similar to this. */
	
	public void start() 
	{ 
		
		// initializing stuff needed for program
		boolean running = true; // this is used in the while loop below
		String userInput = ""; // need this string for user input
		Scanner myScanner = new Scanner(System.in); // scanner object is always needed for user input
		printSeats(); // needed so that the while loop can utilize the printSeats() function

		while (running) // keep going until user enters q
		{
			System.out.println("\nPurchase by (P)rice or (L)ocation, P(R)INT, (Q)uit"); // prompt user to do something
			userInput = myScanner.next(); // read user input
			if (userInput.charAt(0) == 'Q' || userInput.charAt(0) == 'q') 
			{
				System.out.println("We hope to see you again soon.");
				break;
				// if user enters q, print this message and close the program
			} 
			else if (userInput.charAt(0) == 'P' || userInput.charAt(0) == 'p') // execute this block of code if user enters p
			{
				System.out.print("Enter Price (10,20,30,40,50,60):");
				int price = myScanner.nextInt();
				if (getByPrice(price)) // if there's a seat available at the price user entered
				{
					System.out.println("Congratulations, you purchased a ticket for $" + price);
				} 
				else // if there isn't a seat available at the price user entered or if user entered an invalid price
				{
					System.out.println("Sorry, there are either no more tickets available for this price or the price you entered is invalid.");
					/* I apologize for altering the message. I just wanted the message to make more sense 
					 * if the user entered an invalid price
					*/
				}
			} 
			else if (userInput.charAt(0) == 'L' || userInput.charAt(0) == 'l') // execute this block of code if user enters L
			{
				System.out.print("Enter Row and Column (Ex: 4 5): ");
				int row = myScanner.nextInt();
				int col = myScanner.nextInt();
				if (getByLoc(row, col)) // if seat exists and hasn't been purchased yet
				{
					System.out.println("Congratulations, you purchased the ticket at Row " + row + ", Column " + col);
				} 
				else // if seat's already sold/doesn't exist
				{
					System.out.println("Sorry, that seat is already sold or doesn't exist.");
				}
			} 
			else if (userInput.charAt(0) == 'R' || userInput.charAt(0) == 'r') 
			{
				printSeats();
				// if user enters r, execute the printSeats() function
			}
		}
		myScanner.close(); // close the scanner when program's done
		
	}
	
	public static void main(String[] args) 
	{
		//create a new TheaterSeatSeller Object to run simulation
		TheaterSeatSeller mySeller = new TheaterSeatSeller();
		//start simulation
		mySeller.start();	
	}
	
	}
