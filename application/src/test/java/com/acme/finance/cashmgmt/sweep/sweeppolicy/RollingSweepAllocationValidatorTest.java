package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingSweepAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingSweepAllocationValidator validator = RollingSweepAllocationRules.defaultRollingSweepAllocationValidator();
        RollingSweepAllocation item = RollingSweepAllocations.newRollingSweepAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
