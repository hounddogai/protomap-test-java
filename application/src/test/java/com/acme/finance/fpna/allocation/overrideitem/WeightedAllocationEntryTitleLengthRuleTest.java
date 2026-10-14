package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationEntryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WeightedAllocationEntryTitleLengthRule rule = new WeightedAllocationEntryTitleLengthRule(80);
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
