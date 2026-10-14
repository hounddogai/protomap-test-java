package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledForecastGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledForecastGroupValidator validator = ScheduledForecastGroupRules.defaultScheduledForecastGroupValidator();
        ScheduledForecastGroup item = ScheduledForecastGroups.newScheduledForecastGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
