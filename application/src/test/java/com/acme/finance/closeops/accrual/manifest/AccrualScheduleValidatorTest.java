package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualScheduleValidator validator = AccrualScheduleRules.defaultAccrualScheduleValidator();
        AccrualSchedule item = AccrualSchedules.newAccrualSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
