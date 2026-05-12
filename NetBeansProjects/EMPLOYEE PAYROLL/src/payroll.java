import java.util.Scanner;
public class payroll {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter employee id:");
        String EmployeeID = input.nextLine();
     System.out.print("Enter Employee Name:");
     String employeename=input.nextLine();
     System.out.print("Enter Basic salary");
     double basicsalary =input.nextDouble();
     System.out.print("Enter Transport Allowances");
     double transport=input.nextDouble();
     System.out.print("Enter housing Allowances: ");
     double housing = input.nextDouble();
     System.out.print("EnterDeductions");
     double deductions = input.nextDouble();
     double allowance =transport + housing;
     double grossSalary =basicsalary + allowance;
     double tax =grossSalary *0.10;
     double netsalary = grossSalary -tax - deductions;
     System.out.println("\n PAY SLIP");
     System.out.println("Employee ID:" + EmployeeID);
     System.out.println("Employee Name" + employeename);
     System.out.println("Basic Salary" + basicsalary);
     System.out.println("Allowances:" + allowance);
     System.out.println("Deductions:" + deductions);
     System.out.println("Tax (10%:" +tax);
     System.out.println("GrossSalary:" + grossSalary);
     System.out.println("Net Salary: + netsalary");
    input.close();
    
    }
}
    
     
             
    }
}
     
    }
}

