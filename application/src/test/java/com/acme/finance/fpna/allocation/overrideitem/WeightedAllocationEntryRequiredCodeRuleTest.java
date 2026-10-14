package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedAllocationEntryRequiredCodeRule rule = new WeightedAllocationEntryRequiredCodeRule("weighted allocation entry needs this field");
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
