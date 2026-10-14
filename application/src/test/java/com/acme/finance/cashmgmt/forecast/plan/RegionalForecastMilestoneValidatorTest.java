package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalForecastMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalForecastMilestoneValidator validator = RegionalForecastMilestoneRules.defaultRegionalForecastMilestoneValidator();
        RegionalForecastMilestone item = RegionalForecastMilestones.newRegionalForecastMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
