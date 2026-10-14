package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalStandalonePriceSlotPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        GlobalStandalonePriceSlotPhoneLengthRule rule = new GlobalStandalonePriceSlotPhoneLengthRule(120);
        GlobalStandalonePriceSlot item = GlobalStandalonePriceSlots.newGlobalStandalonePriceSlot("x", "y");
        item.setPhone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
