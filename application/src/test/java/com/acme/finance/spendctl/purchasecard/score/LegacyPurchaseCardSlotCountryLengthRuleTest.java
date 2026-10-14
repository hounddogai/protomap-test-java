package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPurchaseCardSlotCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        LegacyPurchaseCardSlotCountryLengthRule rule = new LegacyPurchaseCardSlotCountryLengthRule(255);
        LegacyPurchaseCardSlot item = LegacyPurchaseCardSlots.newLegacyPurchaseCardSlot("x", "y");
        item.setCountry("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
