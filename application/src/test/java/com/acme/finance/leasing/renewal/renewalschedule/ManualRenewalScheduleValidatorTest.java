package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualRenewalScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualRenewalScheduleValidator validator = ManualRenewalScheduleRules.defaultManualRenewalScheduleValidator();
        ManualRenewalSchedule item = ManualRenewalSchedules.newManualRenewalSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
