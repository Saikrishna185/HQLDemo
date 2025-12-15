package org.sk.mavenProject;


import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "kodnestStudent")
public class KodnestStudent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column
    private String name;
    
    @Column
    private String phone;
    
    public KodnestStudent() {
    }
    
    public KodnestStudent(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
    
    public KodnestStudent(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        
        KodnestStudent that = (KodnestStudent) o;
        return id == that.id && Objects.equals(name, that.name) && Objects.equals(phone, that.phone);
    }
    
    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + Objects.hashCode(name);
        result = 31 * result + Objects.hashCode(phone);
        return result;
    }
    
    @Override
    public String toString() {
        return "KodnestStudent{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
