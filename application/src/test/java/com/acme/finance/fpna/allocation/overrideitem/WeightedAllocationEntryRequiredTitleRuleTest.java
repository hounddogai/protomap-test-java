package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationEntryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedAllocationEntryRequiredTitleRule rule = new WeightedAllocationEntryRequiredTitleRule("weighted allocation entry needs this field");
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
