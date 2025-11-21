public class carGame extends vehicle
{
	private int noOfGears;
	private double maxSpeed;
	
	public carGame(String brandName,String color,String fuelType,double maxSpeed,double weight,int seatingCapacity,int noOfGears)
	{
		super(brandName,color,fuelType,maxSpeed,weight,seatingCapacity);
		this.noOfGears=noOfGears;
		this.maxSpeed=maxSpeed;
	}
	public double maxSpeed()
	{
		return maxSpeed;
	}
	public int getGears()
	{
		return noOfGears;
	}
	boolean nitroOn;
	public int startNitro()
	{
		if(currentSpeed+50>maxSpeed)
		{
		    System.out.println("High Speed.");
		}else{
			currentSpeed+=50;
			nitroOn=true;
		}
		
		return currentSpeed;
	}
	public int stopNitro()
	{
		if(nitroOn)
		{
			currentSpeed-=50;
			nitroOn=false;
		}
		else{
			System.out.println("nitro is off");
		}
		
		return currentSpeed;
	}
	int gear=1;
	public int shiftUp()
	{
		gear+=1;
		System.out.println("current gear : ");
		if(gear>=noOfGears)
        {
			gear=noOfGears;
		}
		return gear;
	}
	public int shiftDown()
	{
		gear-=1;
		System.out.println("current gear : ");
		if(gear<=1)
        {
			gear=1;
		}
		return gear;
	}
	public void details()
	{
		super.details();
		System.out.println("7.No Of Gears : "+noOfGears);
	}
}