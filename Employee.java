

package com.mycompany.Employee;
import java.util.*;
public class Employee{
    String name;
    String department;
    double salary;
    Employee(String name,String department,double salary)
    this.name=name;
    this.department= department;
    this.salary= salary;

}
    public static void main(String[] args) {
        Scanner.sc=new scnner(system.in);
        
        int n=sc.nextInt();
        for(int i=0;i<n; i++){
            String name=sc.nrxt();
            String department = sc.next();
            double salary = sc.nextdouble();
            Collection.sort(list,new Comparator<Employee>() {
                Compare (Employee a, Employee b ) {
                    int dept = a.department.compare To (b.department);
                    if (dept!=0){
                        return dept;
                       double.compare(a.salary ,b.salary);
                    });
                    for (Employee e: list){
                        System.out.println (e.name+ " -" + e.department +"-" e.salary);
                    }
                    sc.close();
                }
       
           }
          
    
