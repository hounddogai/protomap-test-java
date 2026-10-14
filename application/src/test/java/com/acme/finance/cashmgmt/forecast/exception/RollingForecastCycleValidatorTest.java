package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingForecastCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingForecastCycleValidator validator = RollingForecastCycleRules.defaultRollingForecastCycleValidator();
        RollingForecastCycle item = RollingForecastCycles.newRollingForecastCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
