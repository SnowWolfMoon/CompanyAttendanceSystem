package com.company.attendance.model;

/**
 * 创建一个Employee类，包含以下属性：employeeid、name、age、department。
 * 作为一个员工的基本信息
 * Employee
 */

public class Employee {

    //Employee Field
    private String employeeid;
    private String name;
    private int age;
    private String department;
    private String email;


    //Employee Constructor
    public Employee() {
    }

    public Employee(String employeeid, String name, int age,String department) {
        this.employeeid = employeeid;
        this.name = name;
        this.age = age;
        this.department = department;
    }


    //Employee Getter and Setter
    public String getEmployeeid() {
        return employeeid;
    }

    //员工id不能修改

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().equals("")) {
            System.out.println("员工姓名不能为空");
            return ;
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 18 || age > 100) {
            System.out.println("员工年龄必须在18到100之间");
            return ;
        }
        this.age = age;
    }


    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.trim().equals("")) {
            System.out.println("员工部门不能为空");
            return ;
        }
        this.department = department;
    }
}
