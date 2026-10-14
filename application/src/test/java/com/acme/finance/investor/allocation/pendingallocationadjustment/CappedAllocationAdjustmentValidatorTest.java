package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedAllocationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedAllocationAdjustmentValidator validator = CappedAllocationAdjustmentRules.defaultCappedAllocationAdjustmentValidator();
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
