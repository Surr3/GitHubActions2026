package car;

import org.junit.jupiter.api.Test;


import static org.junit.Assert.assertEquals;

public class TestCar {
    @Test
    public void testCar(){
        String expected = "UYE 513";

        Car car = new Car();
        car.setRegNumber("UYE 513");
        String actual =  car.getRegNumber();

        assertEquals(expected,actual);
    }

}
