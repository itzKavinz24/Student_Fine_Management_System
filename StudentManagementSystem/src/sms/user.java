package sms;

public class user {

    private int userid;
    private String name;
    private String email;
    private String password;
    private String role;

    public user(int userid, String name, String email,
                String password, String role) {

        this.userid = userid;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public int getUserid() {
        return userid;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }
    public void setName(String name) {
    	this.name=name;
    }
    public void setEmail(String email) {
    	this.email=email;
    }
    public void setPassword(String password) {
    	this.password=password;
    }
    @Override
    public String toString() {
        return "User ID: " + userid +
               ", Name: " + name +
               ", Email: " + email +
               ", Role: " + role;
    }
}