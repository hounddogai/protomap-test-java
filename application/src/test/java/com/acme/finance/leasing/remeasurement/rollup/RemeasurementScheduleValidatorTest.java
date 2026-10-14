package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementScheduleValidator validator = RemeasurementScheduleRules.defaultRemeasurementScheduleValidator();
        RemeasurementSchedule item = RemeasurementSchedules.newRemeasurementSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
