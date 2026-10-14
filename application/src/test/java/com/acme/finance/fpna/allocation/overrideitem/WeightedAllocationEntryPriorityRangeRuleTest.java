package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAllocationEntryPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        WeightedAllocationEntryPriorityRangeRule rule = new WeightedAllocationEntryPriorityRangeRule(255, 86400);
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
