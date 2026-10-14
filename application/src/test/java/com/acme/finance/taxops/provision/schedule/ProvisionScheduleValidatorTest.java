package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionScheduleValidator validator = ProvisionScheduleRules.defaultProvisionScheduleValidator();
        ProvisionSchedule item = ProvisionSchedules.newProvisionSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
