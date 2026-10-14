package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationRollupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AllocationRollupNameLengthRule rule = new AllocationRollupNameLengthRule(120);
        AllocationRollup item = AllocationRollups.newAllocationRollup("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
