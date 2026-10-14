package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusSlotRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        NexusSlotRateRangeRule rule = new NexusSlotRateRangeRule(1.5, 4504.3);
        NexusSlot item = NexusSlots.newNexusSlot("x", "y");
        item.setRate(4505.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
