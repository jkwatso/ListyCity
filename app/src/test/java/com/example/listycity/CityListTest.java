package com.example.listycity;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");

        cityList.add(city); // first time is fine

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city); // adding the same city again should throw
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();

        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCity() {
        CityList list = mockCityList();
        City another = new City("Calgary", "Alberta");
        assertTrue(list.hasCity(mockCity()));
        assertFalse(list.hasCity(another));
    }

    @Test
    void testDelete() {
        CityList list = mockCityList();
        City added = new City("Halifax", "Nova Scotia");
        list.add(added);
        assertEquals(2, list.count());

        list.delete(added);
        assertEquals(1, list.count());
        assertFalse(list.getCities().contains(added));

        assertThrows(IllegalArgumentException.class, () -> list.delete(added));
    }

    @Test
    void testCount() {
        CityList list = mockCityList();
        assertEquals(1, list.count());
        list.add(new City("Regina", "Saskatchewan"));
        assertEquals(2, list.count());
    }

}
