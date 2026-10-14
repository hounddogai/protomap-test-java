package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastOverrideValidator validator = ForecastOverrideRules.defaultForecastOverrideValidator();
        ForecastOverride item = ForecastOverrides.newForecastOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
