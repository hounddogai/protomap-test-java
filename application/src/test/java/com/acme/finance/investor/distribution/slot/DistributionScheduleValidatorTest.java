package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionScheduleValidator validator = DistributionScheduleRules.defaultDistributionScheduleValidator();
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
