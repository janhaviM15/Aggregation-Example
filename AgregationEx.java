package agregation;


public class AgregationEx 
{
	String name;
	int id;
	Address address;
	
	public AgregationEx(String name,int id ,Address address)
	{
		this.name = name;
		this.id = id;
		this.address = address;
	}
	void show()
	{
		System.out.println("Name is:"+name+" Id is:"+id+" Address is"+address.city+","+address.state+","+address.country);
	}

	public static void main(String[] args) 
	{
		Address ad1 = new address("Mumbai","Maharastra","India");
		Address ad2 = new address("Delhi","Delhi","India");
		
		AgregationEx obj1 = new AgregationEx("Ram",101,ad1);
		AgregationEx obj2 = new AgregationEx("John",102,ad2);
		obj1.show();
		obj2.show();
		
	}

}


}
