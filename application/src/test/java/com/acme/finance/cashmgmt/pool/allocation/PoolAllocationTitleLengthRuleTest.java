package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolAllocationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PoolAllocationTitleLengthRule rule = new PoolAllocationTitleLengthRule(255);
        PoolAllocation item = PoolAllocations.newPoolAllocation("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
