package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultSweepSlotRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        DefaultSweepSlotRequiredCategoryRule rule = new DefaultSweepSlotRequiredCategoryRule("default sweep slot needs an entry");
        DefaultSweepSlot item = DefaultSweepSlots.newDefaultSweepSlot("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
