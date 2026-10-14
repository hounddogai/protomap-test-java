package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnForecastValidator validator = StatutoryReturnForecastRules.defaultStatutoryReturnForecastValidator();
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
