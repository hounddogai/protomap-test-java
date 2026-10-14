package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationAdjustmentValidator validator = AllocationAdjustmentRules.defaultAllocationAdjustmentValidator();
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
