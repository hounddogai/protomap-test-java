package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePoolSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AdaptivePoolSlotRequiredNameRule rule = new AdaptivePoolSlotRequiredNameRule("adaptive pool slot needs a value");
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
