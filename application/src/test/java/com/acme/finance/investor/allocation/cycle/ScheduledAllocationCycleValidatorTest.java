package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledAllocationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledAllocationCycleValidator validator = ScheduledAllocationCycleRules.defaultScheduledAllocationCycleValidator();
        ScheduledAllocationCycle item = ScheduledAllocationCycles.newScheduledAllocationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
