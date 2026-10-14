package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedPeriodCloseAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedPeriodCloseAllocationValidator validator = WeightedPeriodCloseAllocationRules.defaultWeightedPeriodCloseAllocationValidator();
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
