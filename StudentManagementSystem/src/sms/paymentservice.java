package sms;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

public class paymentservice {
    private Map<String, List<payment>> payments = new HashMap<>();
    public void add(String email, double amount, int id) {
        payment p = new payment(email, id, amount, LocalDate.now());
        if (payments.containsKey(email)) {
            payments.get(email).add(p);
        } else {
            List<payment> list = new ArrayList<>();
            list.add(p);
            payments.put(email, list);
        }

       
    }
    public void delete(String email,int id) {
    	if(!payments.containsKey(email)) {
    		System.out.println("NO valid record Found");
    	}else {
    		List<payment>mao=payments.get(email);
    		boolean removed=mao.removeIf(p->p.getId()==id);
    		if(removed) {
    			System.out.println("Sucessfull removal of data");
    		}
    		else{
    			System.out.println("The data Could not be found");
    		}
    	}
    }
    public void update(String email,int id,double amount) {
    	if(!payments.containsKey(email)) {
    		System.out.println("No data to e delted");
    	}
    	else {
    		List<payment>check=payments.get(email);
    		for(payment p:check) {
    			if(p.getId()==id) {
    				p.setAmount(amount);
    				System.out.println("Payment updated Sucessfully");
    				return;
    			}
    			
    			
    		}
    		System.out.println("Payemnt id not found");
    	}
    }
    public void viewAllPayments() {

        if (payments.isEmpty()) {
            System.out.println("No payments available.");
            return;
        }

        for (List<payment> list : payments.values()) {

            for (payment p : list) {
                System.out.println(p);
            }
        }
    }
    public void viewByDate(String email,LocalDate date) {
    	if(!payments.containsKey(email)) {
    		System.out.println("NO data found");
    	}else {
    		List<payment>check=payments.get(email);
    		boolean found=false;
    		for(payment p:check) {
    			if(p.getDate().equals(date)) {
    				found=true;
    				System.out.println(p);
    			}
    		}
    		if(!found) {
    			System.out.println("No Amount found for the gven date");
    		}
    	}
    	
    		
    }
    public void viewByDateRange(String email,LocalDate start,LocalDate end) {

				if (!payments.containsKey(email)) {
					System.out.println("No data found");
					return;
				}
				
				List<payment> list = payments.get(email);
				
				boolean found = false;
				
				for (payment p : list) {
				
					LocalDate paymentDate = p.getDate();
				
					if ((paymentDate.isEqual(start) || paymentDate.isAfter(start)) &&
								(paymentDate.isEqual(end) || paymentDate.isBefore(end))) {
				
								System.out.println(p);
								found = true;
						}
					}
				
					if (!found) {
						System.out.println("No payments found in this date range");
					}
			}
    public void viewByEmail(String email) {

        if (!payments.containsKey(email)) {
            System.out.println("No payments found.");
            return;
        }

        for (payment p : payments.get(email)) {
            System.out.println(p);
        }
    }
    
}