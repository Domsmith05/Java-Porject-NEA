/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nealogin;

/**
 *
 * @author smith
 */
class Employee {
    private int employeeid;
    private String firstname, lastname, address1, address2, postcode, email,salary, startdate, taxcode, ninumber, password;
    private Boolean admin;
    // password , String password
    public Employee(int employeeid, String firstname, String lastname, String address1, String address2, String postcode, String email, String salary, String startdate, String taxcode, String ninumber, String password, Boolean admin)
    {
        this.employeeid=employeeid;
        this.firstname=firstname;
        this.lastname=lastname;
        this.address1=address1;
        this.address2=address2;
        this.postcode=postcode;
        this.email=email;
        this.salary=salary;
        this.startdate=startdate;
        this.taxcode=taxcode;
        this.ninumber=ninumber;
        this.password=password;
        this.admin=admin;
      //  this.password=password;
    }
    public int getemployeeid(){
        return employeeid;
    }
    public String getfirstname(){
        return firstname;
    }
    public String getlastname(){
        return lastname;
    }
    public String getaddress1(){
        return address1;
    }
    public String getaddress2(){
        return address2;
    }
    public String getpostcode(){
        return postcode;
    }
    public String getemail(){
        return email;
    }
    public String getsalary(){
        return salary;
    }
    public String getstartdate(){
        return startdate;
    }
    public String gettaxcode(){
        return taxcode;
    }
    public String getninumber(){
        return ninumber;
    }
     public String getpassword(){
        return password;
     }    
     public Boolean getadmin(){
        return admin;     
    }

  //  public String getpassword(){
  //      return password;
   // }



    
    
}
