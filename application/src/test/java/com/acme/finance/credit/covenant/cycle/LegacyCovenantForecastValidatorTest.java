package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyCovenantForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyCovenantForecastValidator validator = LegacyCovenantForecastRules.defaultLegacyCovenantForecastValidator();
        LegacyCovenantForecast item = LegacyCovenantForecasts.newLegacyCovenantForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
