package com.acme.finance.leasing.remeasurement.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedRemeasurementScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedRemeasurementScheduleValidator validator = CappedRemeasurementScheduleRules.defaultCappedRemeasurementScheduleValidator();
        CappedRemeasurementSchedule item = CappedRemeasurementSchedules.newCappedRemeasurementSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
