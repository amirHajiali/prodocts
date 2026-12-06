package module.ntt;

import lombok.Setter;

public class Prodoct {
Prodoct prodoct = new Prodoct();
@Setter
    private String name;
private String  brand;

    public void setBrand(String brand"samsung") {
        this.brand = brand;
    }
    public String getBrand() {
        return brand;
    }

    public void setName(String name"s26") {
        this.name = name;
    }
    }
}

