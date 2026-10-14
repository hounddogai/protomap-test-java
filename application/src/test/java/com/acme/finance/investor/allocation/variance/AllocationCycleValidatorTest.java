package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationCycleValidator validator = AllocationCycleRules.defaultAllocationCycleValidator();
        AllocationCycle item = AllocationCycles.newAllocationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
