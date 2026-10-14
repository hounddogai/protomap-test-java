package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalStandalonePriceSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalStandalonePriceSlotCodeLengthRule rule = new GlobalStandalonePriceSlotCodeLengthRule(255);
        GlobalStandalonePriceSlot item = GlobalStandalonePriceSlots.newGlobalStandalonePriceSlot("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
