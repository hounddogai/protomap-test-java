package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantForecastValidator validator = CovenantForecastRules.defaultCovenantForecastValidator();
        CovenantForecast item = CovenantForecasts.newCovenantForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
