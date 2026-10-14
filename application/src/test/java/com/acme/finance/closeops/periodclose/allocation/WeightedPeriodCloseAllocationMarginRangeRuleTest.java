package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseAllocationMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        WeightedPeriodCloseAllocationMarginRangeRule rule = new WeightedPeriodCloseAllocationMarginRangeRule(6.9, 3125.5);
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("x", "y");
        item.setMargin(3127.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
