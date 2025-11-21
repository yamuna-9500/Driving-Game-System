import java.util.Scanner;
public class main1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		String brandName, color, fuelType,ploughing;
        double maxSpeed, weight,maxAltitude;
        int seatingCapacity, noOfGears;
		
		System.out.println("1.Tractor");
		System.out.println("2.Car");
		System.out.println("3.Aeroplane");
		
		System.out.print("enter your choice : ");
		int choice=sc.nextInt();
		sc.nextLine();
		if(choice==1)
		{
		    System.out.print("enter brand name     : ");
		    brandName=sc.nextLine();
		    System.out.print("enter color          : ");
		    color=sc.nextLine();
		    System.out.print("enter fuel type      : ");
		    fuelType=sc.nextLine();
		    System.out.print("enter maximum speed  : ");
		    maxSpeed=sc.nextDouble();
			sc.nextLine();
		    System.out.print("enter weight         : ");
		    weight=sc.nextDouble();
			sc.nextLine();
		    System.out.print("enter no of seats    : ");
		    seatingCapacity=sc.nextInt();
			sc.nextLine();
		    System.out.print("enter no of gears    : ");
		    noOfGears=sc.nextInt();
			sc.nextLine();
			System.out.print("enter ploughing type : ");
		    ploughing=sc.nextLine();
		
		    tractor tc=new tractor(brandName, color, fuelType, maxSpeed, weight, seatingCapacity, noOfGears,ploughing);
		    System.out.print("Start the Tractor press 1 :");
			int startTractor=sc.nextInt();
			if(startTractor==1)
			{
				tc.start();
				tc.ploughing();
				boolean process=true;
				do
				{
					System.out.println("1.Tractor Details ");
			        System.out.println("2.Turn Left  ");
			        System.out.println("3.Turn Right ");
			        System.out.println("4.Speed Up ");
			        System.out.println("5.Speed Down ");
					System.out.println("6.Shift Up ");
			        System.out.println("7.Shift Down ");
			        System.out.println("8.Brake ");
			        System.out.println("9.Stop the Tractor");
			
			        System.out.print("Enter the Action : ");
			        int action=sc.nextInt();
					if(action==1)
					{
						tc.details();
					}
					else if(action==2)
					{
						tc.left();
					}
					else if(action==3)
					{
						tc.right();
					}
					else if(action==4)
					{
						System.out.println("increasing after current speed : "+tc.speedUp());
					}
					else if(action==5)
					{
						System.out.println("decreasing after current speed : "+tc.speedDown());
					}
					else if(action==6)
					{
						System.out.println("current Gear : "+tc.shiftUp());
					}
					else if(action==7)
					{
						System.out.println("current Gear : "+tc.shiftDown());
					}
					else if(action==8)
					{
						tc.brake();
					}
					else if(action==9)
					{
						tc.stop();
						process=false;
					}
				}
				while(process);
			}
			else 
			{
				System.out.println("First Start the Tractor");
			}
		}
		else if(choice==2)
		{
		    System.out.print("enter brand name       : ");
		    brandName=sc.nextLine();
		    System.out.print("enter color            : ");
		    color=sc.nextLine();
		    System.out.print("enter fuel type        : ");
		    fuelType=sc.nextLine();
		    System.out.print("enter maximum speed    : ");
		    maxSpeed=sc.nextDouble();
			sc.nextLine();
		    System.out.print("enter weight           : ");
		    weight=sc.nextDouble();
			sc.nextLine();
		    System.out.print("enter no of seats      : ");
		    seatingCapacity=sc.nextInt();
			sc.nextLine();
		    System.out.print("enter no of gears    : ");
		    noOfGears=sc.nextInt();
			
		    carGame car=new carGame(brandName, color, fuelType , maxSpeed , weight, seatingCapacity,noOfGears);
		    System.out.print("Start the Tractor press key 1 :");
			int startTractor=sc.nextInt();
			if(startTractor==1)
			{
				car.start();
				boolean process=true;
				do
				{
					System.out.println("1.Car Details ");
			        System.out.println("2.Turn Left  ");
			        System.out.println("3.Turn Right ");
			        System.out.println("4.Speed Up ");
			        System.out.println("5.Speed Down ");
					System.out.println("6.Nitro On");
			        System.out.println("7.Nitro Off");
					System.out.println("8.Shift Up ");
			        System.out.println("9.Shift Down ");
			        System.out.println("10.Brake ");
			        System.out.println("11.Stop the Car");
			
			        System.out.print("Enter the Action : ");
			        int action=sc.nextInt();
					if(action==1)
					{
						car.details();
					}
					else if(action==2)
					{
						car.left();
					}
					else if(action==3)
					{
						car.right();
					}
					else if(action==4)
					{
						System.out.println("increasing after current speed : "+car.speedUp());
					}
					else if(action==5)
					{
						System.out.println("decreasing after current speed : "+car.speedDown());
					}
					else if(action==6)
					{
						System.out.println("increasing after current Speed : "+car.startNitro());
					}
					else if(action==7)
					{
						System.out.println("decreasing after current Speed : "+car.stopNitro());
					}
					else if(action==8)
					{
						System.out.println("current Gear : "+car.shiftUp());
					}
					else if(action==9)
					{
						System.out.println("current Gear : "+car.shiftDown());
					}
					else if(action==10)
					{
						car.brake();
					}
					else if(action==11)
					{
						car.stop();
						process=false;
					}
				}
				while(process);
			}
			else 
			{
				System.out.println("First Start the Car");
			}
		}
		else if(choice==3)
		{
		    System.out.print("enter brand name       : ");
		    brandName=sc.nextLine();
		    System.out.print("enter color            : ");
		    color=sc.nextLine();
		    System.out.print("enter fuel type        : ");
		    fuelType=sc.nextLine();
		    System.out.print("enter maximum speed    : ");
		    maxSpeed=sc.nextDouble();
			sc.nextLine();
		    System.out.print("enter weight           : ");
		    weight=sc.nextDouble();
			sc.nextLine();
		    System.out.print("enter no of seats      : ");
		    seatingCapacity=sc.nextInt();
			sc.nextLine();
			System.out.print("enter maximum Altitude : ");
		    maxAltitude=sc.nextDouble();
		
		    Aeroplane a=new Aeroplane(brandName, color, fuelType, maxSpeed, weight, seatingCapacity,maxAltitude);
		    System.out.print("Start the Plane press Key 1 :");
			int startTractor=sc.nextInt();
			if(startTractor==1)
			{
				a.start();
				boolean process=true;
				do
				{
					System.out.println("1.Plane Details ");
			        System.out.println("2.Turn Left  ");
			        System.out.println("3.Turn Right ");
			        System.out.println("4.Speed Up ");
			        System.out.println("5.Speed Down ");
					System.out.println("6.Speed Up Altitude");
			        System.out.println("7.Speed Down Altitude");
			        System.out.println("8.Brake ");
			        System.out.println("9.Stop the plane");
			
			        System.out.print("Enter the Action : ");
			        int action=sc.nextInt();
					if(action==1)
					{
						a.details();
					}
					else if(action==2)
					{
						a.left();
					}
					else if(action==3)
					{
						a.right();
					}
					else if(action==4)
					{
						System.out.println("increasing after current speed : "+a.speedUp());
					}
					else if(action==5)
					{
						System.out.println("decreasing after current speed : "+a.speedDown());
					}
					else if(action==6)
					{
						System.out.println("increasing after current Altitude : "+a.speedUpAltitude());
					}
					else if(action==7)
					{
						System.out.println("decreasing after current Altitude : "+a.speedDownAltitude());
					}
					else if(action==8)
					{
						a.brake();
					}
					else if(action==9)
					{
						a.stop();
						process=false;
					}
				}
				while(process);
			}
			else 
			{
				System.out.println("First Start the Plane");
			}
		}
		else
		{
			System.out.println("Invalid Choice ");
		}
	}
}