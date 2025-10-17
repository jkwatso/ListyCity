package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */

public class City implements Comparable {
    /** The city name. */
    private String city;

    /** The province name. */
    private String province;

    /**
     * Constructs a City.
     *
     * @param city     the city name
     * @param province the province name
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     *
     * @return the city name
     */
    public String getCityName(){
        return this.city;
    }

    /**
     * Returns the province name.
     *
     * @return the province name
     */
    public String getProvinceName(){
        return this.province;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return Objects.equals(city, other.city)
                && Objects.equals(province, other.province);
    }

    public void setProvince(String province) {
        this.province = province;
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }

    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }
}
