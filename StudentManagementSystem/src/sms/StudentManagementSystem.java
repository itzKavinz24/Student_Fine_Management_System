package sms;

import java.util.*;
import java.time.LocalDate;

public class StudentManagementSystem {
	public static void adminfunct(Scanner sc,paymentservice ps, Map<String, user> usermap) {

System.out.println("------ ADMIN MENU ------");


while (true) {

		System.out.println("\n1. Add Payment");
		System.out.println("2. Delete Payment");
		System.out.println("3. View All Payments");
		System.out.println("4. View Payments By Date");
		System.out.println("5. View Payments By Date Range");
		System.out.println("6. Update Payment");
		System.out.println("7. Logout");
		
		String option = sc.nextLine();
		
		if (option.equals("1")) {
		
		System.out.print("Enter email: ");
		String email = sc.nextLine();
		
		System.out.print("Enter amount: ");
		double amount = sc.nextDouble();
		
		System.out.print("Enter payment ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		ps.add(email, amount, id);
		}
		
		
		else if (option.equals("2")) {
		
		System.out.print("Enter email: ");
		String email = sc.nextLine();
		
		System.out.print("Enter payment ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		ps.delete(email, id);
		}
		
		else if (option.equals("3")) {
		ps.viewAllPayments();
		}
	
		else if (option.equals("4")) {
		
		System.out.print("Enter email: ");
		String email = sc.nextLine();
		
		System.out.print("Enter date (YYYY-MM-DD): ");
		String inputDate = sc.nextLine();
		
		LocalDate date = LocalDate.parse(inputDate);
		
		ps.viewByDate(email, date);
		}
		
		else if (option.equals("5")) {
		
		System.out.print("Enter email: ");
		String email = sc.nextLine();
		
		System.out.print("Enter start date (YYYY-MM-DD): ");
		LocalDate start = LocalDate.parse(sc.nextLine());
		
		System.out.print("Enter end date (YYYY-MM-DD): ");
		LocalDate end = LocalDate.parse(sc.nextLine());
		
		ps.viewByDateRange(email, start, end);
		}
	
		else if (option.equals("6")) {
		
		System.out.print("Enter email: ");
		String email = sc.nextLine();
		
		System.out.print("Enter payment ID: ");
		int id = sc.nextInt();
		
		System.out.print("Enter new amount: ");
		double amount = sc.nextDouble();
		sc.nextLine();
		
		ps.update(email, id, amount);
		}
		
		else if (option.equals("7")) {
		break;
		}
		
		else {
		System.out.println("Invalid option.");
		}
}
}
		public static void cashierfunc(Scanner sc,
	            paymentservice ps) {
	
			System.out.println("------ CASHIER MENU ------");
	
			while (true) {
	
				System.out.println("\n1. Add Payment");
				System.out.println("2. Delete Payment");
				System.out.println("3. Update Payment");
				System.out.println("4. Logout");
				
				String option = sc.nextLine();
				if (option.equals("1")) {
				
				System.out.print("Enter email: ");
				String email = sc.nextLine();
				
				System.out.print("Enter amount: ");
				double amount = sc.nextDouble();
				
				System.out.print("Enter payment ID: ");
				int id = sc.nextInt();
				sc.nextLine();
				
				ps.add(email, amount, id);
	}
	
	else if (option.equals("2")) {
			
			System.out.print("Enter email: ");
			String email = sc.nextLine();
			
			System.out.print("Enter payment ID: ");
			int id = sc.nextInt();
			sc.nextLine();
			
			ps.delete(email, id);
			}
			else if (option.equals("3")) {
			
			System.out.print("Enter email: ");
			String email = sc.nextLine();
			
			System.out.print("Enter payment ID: ");
			int id = sc.nextInt();
			
			System.out.print("Enter new amount: ");
			double amount = sc.nextDouble();
			sc.nextLine();
			
			ps.update(email, id, amount);
	}
	else if (option.equals("4")) {
			break;
	}
	
	else {
			System.out.println("Invalid option.");
		}
	}
}
	public static void studentfun(Scanner sc,user currentUser,paymentservice ps) {
		System.out.println("--------- STUDENT OPTIONS-----------");
		while(true) {
			 	System.out.println("\n1. View Profile");
		        System.out.println("2. Edit Profile");
		        System.out.println("3. View My Payments");
		        System.out.println("4. Logout");
		        String option = sc.nextLine();

		        if (option.equals("1")) {

		            System.out.println("User ID: " + currentUser.getUserid());
		            System.out.println("Name: " + currentUser.getName());
		            System.out.println("Email: " + currentUser.getEmail());
		            System.out.println("Role: " + currentUser.getRole());
		        }
		        else if (option.equals("2")) {

		            System.out.print("Enter new name: ");
		            String newName = sc.nextLine();

		            System.out.print("Enter new email: ");
		            String newEmail = sc.nextLine();

		            currentUser.setName(newName);
		            currentUser.setEmail(newEmail);

		            System.out.println("Profile updated successfully.");
		        }
		        else if (option.equals("3")) {

		            ps.viewByEmail(currentUser.getEmail());
		        }

		        else if (option.equals("4")) {
		            break;
		        }

		        else {
		            System.out.println("Invalid option.");
		        }
		}
	}


    public static void main(String[] args) {

        Map<String, user> usermap = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        paymentservice ps=new paymentservice();

        System.out.println("===== Student Management System =====");

        while (true) {

            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            String choice = sc.nextLine();

            if (choice.equals("1")) {

                System.out.print("Enter User ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                System.out.print("Enter Role (admin/cashier/student): ");
                String role = sc.nextLine();

     
                if (usermap.containsKey(email)) {
                    System.out.println("User already exists with this email.");
                    continue;
                }

                user newUser = new user(id, name, email, password, role);
                usermap.put(email, newUser);

                System.out.println("Registration Successful!");

            }

            else if (choice.equals("2")) {

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                if (usermap.containsKey(email)) {

                    user existingUser = usermap.get(email);

                    if (existingUser.getPassword().equals(password)) {

                        System.out.println("Login Successful!");

                        String role = existingUser.getRole();

                        if (role.equalsIgnoreCase("admin")) {
                            System.out.println("Welcome Admin");
                            
                            adminfunct(sc,ps,usermap);
                        }
                        else if (role.equalsIgnoreCase("cashier")) {
                            System.out.println("Welcome Cashier");
                            cashierfunc(sc,ps);
                 
                        }
                        else {
                            System.out.println("Welcome Student");
                            studentfun(sc,existingUser,ps);
                            
                            
                        }

                    } else {
                        System.out.println("Wrong Password.");
                    }

                } else {
                    System.out.println("User not found.");
                }
            }

            else if (choice.equals("3")) {
                System.out.println("Exiting System...");
                break;
            }

            else {
                System.out.println("Invalid option.");
            }
        }

        sc.close();
    }
}