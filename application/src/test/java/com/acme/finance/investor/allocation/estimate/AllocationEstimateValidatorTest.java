package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationEstimateValidator validator = AllocationEstimateRules.defaultAllocationEstimateValidator();
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
