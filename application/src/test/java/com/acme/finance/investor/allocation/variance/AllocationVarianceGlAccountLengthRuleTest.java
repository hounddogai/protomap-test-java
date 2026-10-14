package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationVarianceGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        AllocationVarianceGlAccountLengthRule rule = new AllocationVarianceGlAccountLengthRule(86400);
        AllocationVariance item = AllocationVariances.newAllocationVariance("x", "y");
        item.setGlAccount("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
