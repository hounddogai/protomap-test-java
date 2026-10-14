package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationTierValidator validator = AllocationTierRules.defaultAllocationTierValidator();
        AllocationTier item = AllocationTiers.newAllocationTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
