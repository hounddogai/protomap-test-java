package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationOverrideCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        AllocationOverrideCreatedAtRangeRule rule = new AllocationOverrideCreatedAtRangeRule(64, 3600);
        AllocationOverride item = AllocationOverrides.newAllocationOverride("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
