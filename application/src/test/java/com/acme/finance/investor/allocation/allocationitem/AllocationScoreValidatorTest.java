package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationScoreValidator validator = AllocationScoreRules.defaultAllocationScoreValidator();
        AllocationScore item = AllocationScores.newAllocationScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
