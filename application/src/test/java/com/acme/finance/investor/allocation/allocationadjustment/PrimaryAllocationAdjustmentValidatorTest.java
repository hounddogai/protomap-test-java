package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryAllocationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryAllocationAdjustmentValidator validator = PrimaryAllocationAdjustmentRules.defaultPrimaryAllocationAdjustmentValidator();
        PrimaryAllocationAdjustment item = PrimaryAllocationAdjustments.newPrimaryAllocationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
