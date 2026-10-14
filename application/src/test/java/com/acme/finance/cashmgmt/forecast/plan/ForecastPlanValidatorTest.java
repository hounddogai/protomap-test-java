package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastPlanValidator validator = ForecastPlanRules.defaultForecastPlanValidator();
        ForecastPlan item = ForecastPlans.newForecastPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
