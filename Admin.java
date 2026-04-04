package edubridge;

public class Admin extends User{

	public Admin(int id, String name, String email) {
		super(id, name, email);
	}
    
	public void block_user(User u) {
		System.out.println("Admin blocked user:"+u);
	}
	
	public static void main(String args[]) {
		Admin a=new Admin(501,"Admin","Admin@gmail.com");
		a.details();
		
		Customer c=new Customer(502,"Cust1","Cust1@gmail.com");
		c.details();
		c.buy_product("TV");
		
		Seller s=new Seller(503,"seller1","seller1@gmail.com");
		s.details();
		s.add_product("Mobile");
		
		a.block_user(c);
	}
}
