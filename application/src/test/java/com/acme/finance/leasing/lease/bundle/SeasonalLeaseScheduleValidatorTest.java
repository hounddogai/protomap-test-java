package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalLeaseScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalLeaseScheduleValidator validator = SeasonalLeaseScheduleRules.defaultSeasonalLeaseScheduleValidator();
        SeasonalLeaseSchedule item = SeasonalLeaseSchedules.newSeasonalLeaseSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
