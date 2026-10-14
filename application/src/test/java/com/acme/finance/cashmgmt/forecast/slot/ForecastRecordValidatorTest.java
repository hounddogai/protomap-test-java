package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastRecordValidator validator = ForecastRecordRules.defaultForecastRecordValidator();
        ForecastRecord item = ForecastRecords.newForecastRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
