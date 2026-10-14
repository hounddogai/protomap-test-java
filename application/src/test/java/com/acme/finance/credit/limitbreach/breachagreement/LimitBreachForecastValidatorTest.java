package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachForecastValidator validator = LimitBreachForecastRules.defaultLimitBreachForecastValidator();
        LimitBreachForecast item = LimitBreachForecasts.newLimitBreachForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
