package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationCheckpointBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        AllocationCheckpointBudgetRangeRule rule = new AllocationCheckpointBudgetRangeRule(7.8, 740.4);
        AllocationCheckpoint item = AllocationCheckpoints.newAllocationCheckpoint("x", "y");
        item.setBudget(741.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
