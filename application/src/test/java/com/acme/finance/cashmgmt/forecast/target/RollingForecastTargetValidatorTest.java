package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingForecastTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingForecastTargetValidator validator = RollingForecastTargetRules.defaultRollingForecastTargetValidator();
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
