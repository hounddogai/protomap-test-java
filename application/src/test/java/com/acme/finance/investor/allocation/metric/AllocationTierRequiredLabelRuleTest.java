package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationTierRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AllocationTierRequiredLabelRule rule = new AllocationTierRequiredLabelRule("allocation tier needs a value");
        AllocationTier item = AllocationTiers.newAllocationTier("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
