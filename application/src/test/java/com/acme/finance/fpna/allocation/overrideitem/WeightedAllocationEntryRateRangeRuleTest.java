package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAllocationEntryRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        WeightedAllocationEntryRateRangeRule rule = new WeightedAllocationEntryRateRangeRule(1.5, 4325.8);
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("x", "y");
        item.setRate(4327.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
