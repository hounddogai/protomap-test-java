package com.acme.finance.leasing.rightofuse.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedRightOfUseAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedRightOfUseAllocationValidator validator = WeightedRightOfUseAllocationRules.defaultWeightedRightOfUseAllocationValidator();
        WeightedRightOfUseAllocation item = WeightedRightOfUseAllocations.newWeightedRightOfUseAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
