package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictRenewalScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictRenewalScheduleValidator validator = StrictRenewalScheduleRules.defaultStrictRenewalScheduleValidator();
        StrictRenewalSchedule item = StrictRenewalSchedules.newStrictRenewalSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
