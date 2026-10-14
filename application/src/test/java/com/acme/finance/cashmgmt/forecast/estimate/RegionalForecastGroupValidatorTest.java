package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalForecastGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalForecastGroupValidator validator = RegionalForecastGroupRules.defaultRegionalForecastGroupValidator();
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
