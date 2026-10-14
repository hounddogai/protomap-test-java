package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationVarianceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationVarianceTitleLengthRule rule = new AllocationVarianceTitleLengthRule(64);
        AllocationVariance item = AllocationVariances.newAllocationVariance("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
