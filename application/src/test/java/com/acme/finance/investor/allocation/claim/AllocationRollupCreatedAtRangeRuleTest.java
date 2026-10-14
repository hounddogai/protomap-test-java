package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationRollupCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        AllocationRollupCreatedAtRangeRule rule = new AllocationRollupCreatedAtRangeRule(80, 1000);
        AllocationRollup item = AllocationRollups.newAllocationRollup("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
