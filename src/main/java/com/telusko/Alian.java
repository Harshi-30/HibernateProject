package com.telusko;

import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;


import java.util.List;

@Entity
public class Alian {
    @Id
    private int aId;
    private  String aName;
    private String tec;


    @OneToMany
    private List<Laptop> laptops;

    public String getaName() {
        return aName;
    }
    public void setaName(String aName) {
        this.aName = aName;
    }
    public int getaId() {
        return aId;
    }
    public void setaId(int aId) {this.aId = aId;}
    public String getTec() {
        return tec;
    }
    public void setTec(String tec) {
        this.tec = tec;
    }

    public List<Laptop> getLaptops() {
        return laptops;
    }
    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    @Override
    public String toString() {
        return "Alian{" +
                "aId=" + aId +
                ", aName='" + aName + '\'' +
                ", tec='" + tec + '\'' +
                ", laptops=" + laptops +
                '}';
    }
}
