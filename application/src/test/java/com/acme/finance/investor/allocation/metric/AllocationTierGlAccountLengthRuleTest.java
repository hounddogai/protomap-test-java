package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationTierGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        AllocationTierGlAccountLengthRule rule = new AllocationTierGlAccountLengthRule(3600);
        AllocationTier item = AllocationTiers.newAllocationTier("x", "y");
        item.setGlAccount("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
