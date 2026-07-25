package org.first_example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
//@Table(name ="Alien_table")
public class alien {
    @Id
    private int id;
   // @Column(name ="alien_id")
    private String name;
    private String tech;
    /*@OneToOne
    private Laptop laptop;*/
@OneToMany(mappedBy ="alien1" )
    private List<Laptop> laptops;

//    @Transient // will not store in database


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

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }



 /* public Laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }*/

    public List<Laptop> getLaptops() {
        return laptops;
    }

    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    @Override
    public String toString() {
        return "alien{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", laptop=" + laptops +
                ", tech='" + tech + '\'' +
                '}';
    }
}
