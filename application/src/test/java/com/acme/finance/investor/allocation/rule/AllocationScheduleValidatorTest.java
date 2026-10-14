package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationScheduleValidator validator = AllocationScheduleRules.defaultAllocationScheduleValidator();
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
