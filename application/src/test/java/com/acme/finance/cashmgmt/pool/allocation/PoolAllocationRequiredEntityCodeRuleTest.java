package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolAllocationRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        PoolAllocationRequiredEntityCodeRule rule = new PoolAllocationRequiredEntityCodeRule("pool allocation needs this field");
        PoolAllocation item = PoolAllocations.newPoolAllocation("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
