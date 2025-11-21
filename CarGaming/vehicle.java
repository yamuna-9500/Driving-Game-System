interface printable
{
	void details();
	void start();
	void stop();
	void left();
	int speedUp();
	int speedDown();
	void right();
	void brake();
}
public class vehicle implements printable
{
	private String brandName;
	private String color;
	private String fuelType;
	private double maxSpeed;
	private double weight;
	private int seatingCapacity;
	
	public vehicle(String brandName,String color,String fuelType,double maxSpeed,double weight,int seatingCapacity)
	{
		this.brandName=brandName;
		this.color=color;
		this.fuelType=fuelType;
		this.maxSpeed=maxSpeed;
		this.weight=weight;
		this.seatingCapacity=seatingCapacity;
	}
	/*
	void setcColor(String color)
	{
		this.color=color;
	}
	void setBrandName(String brandName)
	{
		this.brandName=brandName;
	}
	void setFuelType(String fuelType)
	{
		this.fuelType=fuelType;
	}
	void setMaxSpeed(double maxSpeed)
	{
		this.maxSpeed=maxSpeed;
	}
	void setWeight(double weight)
	{
		this.weight=weight;
	}
	void setSeat(int seatingCapacity)
	{
		this.seatingCapacity=seatingCapacity;
	}
	void setGears()
	{
		this.noOfGears=noOfGears;
	}
	
	*/
	public String getColor()
	{
		return color;
	}
	public String getBrandName()
	{
		return brandName;
	}
	public String getFuelType()
	{
		return fuelType;
	}
	public double getMaxSpeed()
	{
		return maxSpeed;
	}
	public double getWeight()
	{
		return weight;
	}
	public int getSeat()
	{
		return seatingCapacity;
	}
	public void details()
	{
		System.out.println("1.Brand Name       : "+brandName);
		System.out.println("2.Color            : "+color);
		System.out.println("3.Fuel Type        : "+fuelType);
		System.out.println("4.Maximum Speed    : "+maxSpeed);
		System.out.println("5.Weight           : "+weight);
		System.out.println("6.Seating Capacity : "+seatingCapacity);
	}
	boolean engineStart;
	public void start()
	{
		System.out.println("started...");
		engineStart=true;
	}
	public void stop()
	{
		if(!engineStart)
		{
			System.out.println("stop the tractor...");
			engineStart=false;
		}
	}
	int currentSpeed=10;
	public int speedUp()
	{
		
		if(currentSpeed+10>maxSpeed)
		{
		    System.out.println("High Speed.");
		}else{
			currentSpeed+=10;
		}
		
		return currentSpeed;
	}
	public int speedDown()
	{
		if(currentSpeed-10<0)
		{
		    System.out.println("Speed is Low.");
		}else{
			currentSpeed-=10;
		}
		return currentSpeed;
	}
	public void left()
	{
		System.out.println("turn left...");
	}
	public void right()
	{
		System.out.println("turn right...");
	}
	public void brake()
	{
		System.out.println("break ....");
		int speed=0;
		currentSpeed=speed;
	}
}