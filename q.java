class vehicle{
	int tyres;
	String brand;
	int max_speed;
	int cost;
	vehicle(int t,String b, int m, int c){
		this.tyres = t;
		this.brand = b;
		this.max_speed = m;
		this.cost = c;
	}
	void v_print(){
		System.out.println("vehivle info...\n");
		System.out.println("tyres : "+tyres+" brand : "+brand+" max_speed : "+max_speed + " cost : "+cost);
	}
}

class cars extends vehicle{
	int doors;
	int seats;
	cars(int t,String b, int m, int c, int doors, int seats){
		super(t,b,m,c);
		this.doors = doors;
		this.seats = seats;
	}
	void c_print(){
		this.v_print();
		System.out.println("no. of door : "+doors + " seats : "+seats);
	}
}

class bikes extends vehicle{
	String helmet_brand;
	bikes(int t,String b, int m, int c,String h){
		super(t,b,m, c);
		this.helmet_brand = h;
	}
}

/*class petrol_cars extends cars{
	int mileage_per_ltr_petrol;

}

class diesel_cars extends cars{
	int mileage_per_ltr_diesel;
}

class EV_cars extends cars{
	int motor_power;
}*/



class k{
	public static void main(String[] args){
		cars swift = new cars(4,"suzuki", 50,100000,4,5);
		swift.c_print();
		swift.v_print();
	}
}