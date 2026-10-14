package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationVarianceLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        AllocationVarianceLocaleLengthRule rule = new AllocationVarianceLocaleLengthRule(80);
        AllocationVariance item = AllocationVariances.newAllocationVariance("x", "y");
        item.setLocale("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
