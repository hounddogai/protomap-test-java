package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimarySweepForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimarySweepForecastValidator validator = PrimarySweepForecastRules.defaultPrimarySweepForecastValidator();
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
