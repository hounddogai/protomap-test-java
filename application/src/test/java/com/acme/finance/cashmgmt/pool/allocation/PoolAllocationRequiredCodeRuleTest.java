package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolAllocationRequiredCodeRule rule = new PoolAllocationRequiredCodeRule("pool allocation needs a value");
        PoolAllocation item = PoolAllocations.newPoolAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
