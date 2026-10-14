package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationVarianceCodeLengthRule rule = new AllocationVarianceCodeLengthRule(16);
        AllocationVariance item = AllocationVariances.newAllocationVariance("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
