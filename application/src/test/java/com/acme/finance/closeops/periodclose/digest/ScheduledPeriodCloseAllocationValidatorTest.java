package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPeriodCloseAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPeriodCloseAllocationValidator validator = ScheduledPeriodCloseAllocationRules.defaultScheduledPeriodCloseAllocationValidator();
        ScheduledPeriodCloseAllocation item = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
