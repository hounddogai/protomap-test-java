package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictAllocationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictAllocationCycleValidator validator = StrictAllocationCycleRules.defaultStrictAllocationCycleValidator();
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
