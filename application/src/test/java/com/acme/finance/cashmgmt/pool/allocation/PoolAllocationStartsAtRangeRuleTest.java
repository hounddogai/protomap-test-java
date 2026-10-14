package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolAllocationStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        PoolAllocationStartsAtRangeRule rule = new PoolAllocationStartsAtRangeRule(16, 80);
        PoolAllocation item = PoolAllocations.newPoolAllocation("x", "y");
        item.setStartsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
