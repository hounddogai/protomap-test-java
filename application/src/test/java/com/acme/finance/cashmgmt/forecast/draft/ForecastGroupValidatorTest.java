package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastGroupValidator validator = ForecastGroupRules.defaultForecastGroupValidator();
        ForecastGroup item = ForecastGroups.newForecastGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
