import java.util.Scanner;
public class tractor extends vehicle
{
	private String ploughing;
	private int noOfGears;
	
	public tractor(String brandName,String color,String fuelType,double maxSpeed,double weight,int seatingCapacity,int noOfGears,String ploughing)
	{
		super(brandName,color,fuelType,maxSpeed,weight,seatingCapacity);
		this.ploughing=ploughing;
		this.noOfGears=noOfGears;
	}
	public String getPloughing()
	{
		return ploughing;
	}
	public int getGears()
	{
		return noOfGears;
	}
    public void ploughing()
	{
		System.out.println(" ploughing is Operated ");
	}
	int gear=1;
	public int shiftUp()
	{
		gear+=1;
		if(gear>=noOfGears)
        {
			gear=noOfGears;
		}
		return gear;
	}
	public int shiftDown()
	{
		gear-=1;
		if(gear<=1)
        {
			gear=1;
		}
		return gear;
	}
	public void details()
	{
		super.details();
		System.out.println("7.No Of Gears      : "+noOfGears);
		System.out.println("8.ploughing type   : "+ploughing);
	}
}                                                                                                        