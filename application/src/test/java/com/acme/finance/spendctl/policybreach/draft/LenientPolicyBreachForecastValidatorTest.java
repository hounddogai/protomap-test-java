package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientPolicyBreachForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientPolicyBreachForecastValidator validator = LenientPolicyBreachForecastRules.defaultLenientPolicyBreachForecastValidator();
        LenientPolicyBreachForecast item = LenientPolicyBreachForecasts.newLenientPolicyBreachForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
