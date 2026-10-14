package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultSweepSlotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DefaultSweepSlotTitleLengthRule rule = new DefaultSweepSlotTitleLengthRule(80);
        DefaultSweepSlot item = DefaultSweepSlots.newDefaultSweepSlot("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
