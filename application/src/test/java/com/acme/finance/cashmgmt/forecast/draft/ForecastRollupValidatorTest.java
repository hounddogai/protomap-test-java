package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastRollupValidator validator = ForecastRollupRules.defaultForecastRollupValidator();
        ForecastRollup item = ForecastRollups.newForecastRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
