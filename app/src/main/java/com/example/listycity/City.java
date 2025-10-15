package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;


    /**
     * constructs a city object with given name and province
     * @param city, name of city
     * @param province  name of province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets name of city
     * @return the city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * gets name of province
     * @return returns the province name
     */
    String getProvinceName() {
        return this.province;
    }


    /**
     * compares this city to another city in alphabetical order by city name
     * @param o the object to be compared
     * @return negative, 0, or positive integer as this city is greater than , less than or equal too current city
     * */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     *  check if this city is equal to another object
     * @param o the object to compare with
     * @return true if both cities have same province and name and return false if they don't
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (getClass() != o.getClass()) return false;
        City otherCity = (City) o;
        return city.equals(otherCity.city) && province.equals(otherCity.province);
    }

    /**
     * Returns hash code for this city
     * @return hash code based on city name and province
     */
    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }

}