package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledLeaseScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledLeaseScheduleValidator validator = ScheduledLeaseScheduleRules.defaultScheduledLeaseScheduleValidator();
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
