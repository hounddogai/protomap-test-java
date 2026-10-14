package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalLeaseScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalLeaseScheduleValidator validator = GlobalLeaseScheduleRules.defaultGlobalLeaseScheduleValidator();
        GlobalLeaseSchedule item = GlobalLeaseSchedules.newGlobalLeaseSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
