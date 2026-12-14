package com.company.attendance;

/**
 * 主方法
 * 初始启动
 */

import com.company.attendance.model.Employee;
public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("emp001", "John", 30, "IT");
        Employee employee2 = new Employee("emp002", "Jane", 25, "HR");

        System.out.printf(" id : %s%n name : %s%n age : %d%n department : %s%n%n "
        ,employee1.getEmployeeid(),employee1.getName(),employee1.getAge(),employee1.getDepartment());
        System.out.printf("id : %s%n name : %s%n age : %d%n department : %s%n "
        ,employee2.getEmployeeid(),employee2.getName(),employee2.getAge(),employee2.getDepartment());
        System.out.println(employee2.getName());
    }

}
