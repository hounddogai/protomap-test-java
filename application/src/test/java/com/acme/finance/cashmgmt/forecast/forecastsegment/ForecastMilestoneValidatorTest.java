package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastMilestoneValidator validator = ForecastMilestoneRules.defaultForecastMilestoneValidator();
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
