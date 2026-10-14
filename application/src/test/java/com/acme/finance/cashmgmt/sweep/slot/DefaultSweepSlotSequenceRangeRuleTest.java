package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSweepSlotSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        DefaultSweepSlotSequenceRangeRule rule = new DefaultSweepSlotSequenceRangeRule(32, 120);
        DefaultSweepSlot item = DefaultSweepSlots.newDefaultSweepSlot("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
