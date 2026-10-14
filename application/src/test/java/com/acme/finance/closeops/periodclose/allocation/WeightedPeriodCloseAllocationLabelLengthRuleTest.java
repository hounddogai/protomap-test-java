package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseAllocationLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedPeriodCloseAllocationLabelLengthRule rule = new WeightedPeriodCloseAllocationLabelLengthRule(3600);
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
