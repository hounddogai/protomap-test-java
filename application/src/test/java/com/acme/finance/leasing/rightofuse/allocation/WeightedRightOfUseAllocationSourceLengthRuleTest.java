package com.acme.finance.leasing.rightofuse.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRightOfUseAllocationSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        WeightedRightOfUseAllocationSourceLengthRule rule = new WeightedRightOfUseAllocationSourceLengthRule(1000);
        WeightedRightOfUseAllocation item = WeightedRightOfUseAllocations.newWeightedRightOfUseAllocation("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
