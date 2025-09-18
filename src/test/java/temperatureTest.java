import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import com.example.TemperatureConverter;

public class temperatureTest {

    @Test
    public void testIsExtremeTemp() {
        assertEquals(true, TemperatureConverter.isExtremeTemp(-50));
        assertEquals(false, TemperatureConverter.isExtremeTemp(20));
        assertEquals(true, TemperatureConverter.isExtremeTemp(60));
    }

    @Test
    public void testCelsiusToFahrenheit() {
        assertEquals(212, TemperatureConverter.celciusToFahrenheit(100));
        assertEquals(-40, TemperatureConverter.celciusToFahrenheit(-40));
        assertEquals(32, TemperatureConverter.celciusToFahrenheit(0));
    }

    @Test
    public void testFahrenheitToCelsius() {
        assertEquals(100, TemperatureConverter.fahrenheitToCelsius(212));
        assertEquals(-40, TemperatureConverter.fahrenheitToCelsius(-40));
        assertEquals(0, TemperatureConverter.fahrenheitToCelsius(32));
    }

    @Test
    public void testKelvinToCelsius() {
        assertEquals(0, TemperatureConverter.kelvinToCelsius(273.15), 0.01);
        assertEquals(100, TemperatureConverter.kelvinToCelsius(373.15), 0.01);
        assertEquals(-273.15, TemperatureConverter.kelvinToCelsius(0), 0.01);
    }
}

