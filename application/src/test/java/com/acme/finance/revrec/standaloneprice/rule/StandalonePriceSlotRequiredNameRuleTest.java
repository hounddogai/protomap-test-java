package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StandalonePriceSlotRequiredNameRule rule = new StandalonePriceSlotRequiredNameRule("standalone price slot needs a value");
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
