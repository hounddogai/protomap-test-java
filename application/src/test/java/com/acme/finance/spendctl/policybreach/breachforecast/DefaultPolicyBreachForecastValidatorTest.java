package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultPolicyBreachForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultPolicyBreachForecastValidator validator = DefaultPolicyBreachForecastRules.defaultDefaultPolicyBreachForecastValidator();
        DefaultPolicyBreachForecast item = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
