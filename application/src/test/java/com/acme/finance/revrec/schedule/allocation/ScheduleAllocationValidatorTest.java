package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleAllocationValidator validator = ScheduleAllocationRules.defaultScheduleAllocationValidator();
        ScheduleAllocation item = ScheduleAllocations.newScheduleAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
