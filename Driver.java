import java.util.Scanner;  //may be necessary for input

import javax.swing.JOptionPane;  //may be necessary for input

import kareltherobot.*;

public class Driver implements Directions {

private static Robot r; 
private static int st = 0;
private static int av = 0;


	
	public static void main(String[] args) {

		// LEAVE THIS ALONE!!!!!!
		Driver d = new Driver();


    String wrldName = "finalTestWorld2024.wld";

	World.readWorld(wrldName);
    World.setVisible(true);
	double largest_pile = 0;
	double piles = 0;
	double total_piles = 0;
	double total = 0;
	double area = 0;


	Scanner scanner = new Scanner(System.in);

	System.out.println("Please enter coordinates to start (at top right of the plot!)");
    System.out.print("Street to start on: ");
    int y = scanner.nextInt();
	System.out.print("Avenue to start on: ");
    int x = scanner.nextInt();

	Robot r = new Robot(y,x,East,0);
	World.setDelay(0);

	boolean clear = r.frontIsClear();
	for (;clear == true;){
		while (clear == true){
			boolean scan = r.nextToABeeper();
			if (scan == false && clear == true){
				area++;
				r.move();
				scan = r.nextToABeeper();
			}
			int beepers = 0;
			piles = 0;
			while (scan == true){
				r.pickBeeper();
				total++;
				scan = r.nextToABeeper();
				beepers++;
				piles++;
				if (piles == 1){
					total_piles = total_piles + piles;
				}
				if (beepers > largest_pile){
					largest_pile = beepers;
					st = r.street();
					av = r.avenue();
				}
				
			
			}
			clear = r.frontIsClear();
		}
		clear = r.frontIsClear();
		boolean FaceEast = r.facingEast();
		boolean FaceWest = r.facingWest();
		if (clear == false){
			if (FaceEast==true){
				r.turnLeft();
				clear = r.frontIsClear();
				if (clear == true){
					area++;
					r.move();
					r.turnLeft();
					clear = r.frontIsClear();
				} else {
					area++;
					int relative_st = st - y;
					int relative_av = av - x;
					System.out.println("Area of Room: " + (area));
					System.out.println("Total Ammount of Piles: " + total_piles + " piles");
					System.out.println("Total Beepers: " + total + " beepers");
					System.out.println("The largest pile's size: " + largest_pile + " beepers");
					System.out.println("Location of Largest Pile (From Bottom Left Corner): " + relative_st + " North and " + relative_av + " East" );
					System.out.println("Average pile size: " + (total/total_piles) + " beepers");
					System.out.println("Percent room dirty: " + (((total_piles*100)/area)));				}
				}
			else if (FaceWest==true){
				r.turnLeft();
				r.turnLeft();
				r.turnLeft();
				clear = r.frontIsClear();
				if (clear == true){
					area++;					
					r.move();
					r.turnLeft();
					r.turnLeft();
					r.turnLeft();;
					clear = r.frontIsClear();
				} else {
					area++;
					System.out.println("Area of Room: " + (area));
					System.out.println("Total Ammount of Piles: " + total_piles + " piles");
					System.out.println("Total Beepers: " + total + " beepers");
					System.out.println("The largest pile's size: " + largest_pile + " beepers");
					System.out.println("Location of Largest Pile: " + st + ", " + av + ")" );
					System.out.println("Average pile size: " + (total/total_piles) + " beepers");
					System.out.println("Percent room dirty: " + (((total_piles*100)/area))+"%");
				}		
			}

			} 


	} 
  }

	
}
