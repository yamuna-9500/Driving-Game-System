public class Aeroplane extends vehicle
{
	private double maxAltitude;
	
	public Aeroplane(String brandName,String color,String fuelType,double maxSpeed,double weight,int seatingCapacity,double maxAltitude)
	{
		super(brandName,color,fuelType,maxSpeed,weight,seatingCapacity);
		this.maxAltitude=maxAltitude;
	}
	public double getMaxAltitude()
	{
		return maxAltitude;
	}
	int currentAltitude=10;
    public int speedUpAltitude()
	{
		if(currentAltitude+10>maxAltitude)
		{
		    System.out.println("Altitude is High.");
		}else{
			currentAltitude+=10;
		}
		
		return currentAltitude;
	}
	public int speedDownAltitude()
	{
		if(currentAltitude-10<0)
		{
		    System.out.println("Altitude is Low.");
		}else{
			currentAltitude-=10;
		}
		return currentAltitude;
	}
	public void details()
	{
		super.details();
		System.out.println("8.maximum Altitude : "+maxAltitude);
	}
}