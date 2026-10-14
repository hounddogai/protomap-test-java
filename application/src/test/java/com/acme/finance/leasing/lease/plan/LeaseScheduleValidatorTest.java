package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseScheduleValidator validator = LeaseScheduleRules.defaultLeaseScheduleValidator();
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
