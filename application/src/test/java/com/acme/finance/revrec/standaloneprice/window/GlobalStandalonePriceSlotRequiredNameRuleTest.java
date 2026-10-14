package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalStandalonePriceSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        GlobalStandalonePriceSlotRequiredNameRule rule = new GlobalStandalonePriceSlotRequiredNameRule("global standalone price slot needs this field");
        GlobalStandalonePriceSlot item = GlobalStandalonePriceSlots.newGlobalStandalonePriceSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
