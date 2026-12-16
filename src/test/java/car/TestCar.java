package car;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestCar {
    @Test
    public void testCar(){
        String expected = "UYE 514";

        Car car = new Car();
        car.setRegNumber("UYE 514");
        String actual =  car.getRegNumber();

        assertEquals(expected,actual);
    }

}
