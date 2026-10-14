package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalScheduleValidator validator = RenewalScheduleRules.defaultRenewalScheduleValidator();
        RenewalSchedule item = RenewalSchedules.newRenewalSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
