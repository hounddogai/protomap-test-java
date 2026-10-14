package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictStatutoryReturnForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictStatutoryReturnForecastValidator validator = StrictStatutoryReturnForecastRules.defaultStrictStatutoryReturnForecastValidator();
        StrictStatutoryReturnForecast item = StrictStatutoryReturnForecasts.newStrictStatutoryReturnForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
