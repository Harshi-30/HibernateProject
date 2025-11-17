package com.telusko;

import jakarta.persistence.*;
import org.w3c.dom.ls.LSOutput;
@Entity
@Table(name = "Student_Table")
public class Student {
    @Id
    @Column(name="Student_Roll_No.")
    private int rollNo;
    @Column(name = "Student_Name")
    private String sName;
    @Transient
    private int sAge;

    public int getRollNo(){
        return rollNo;
    }
    public void setRollNo(int rollNo){
        this.rollNo = rollNo;
    }
    public String getsName(){
        return sName;

    }
    public void setsName(String sName){
        this.sName = sName;
    }

    public int getsAge() {
        return sAge;
    }

    public void setsAge(int sAge) {
        this.sAge = sAge;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", sName='" + sName + '\'' +
                ", sAge=" + sAge +
                '}';
    }

//
}
