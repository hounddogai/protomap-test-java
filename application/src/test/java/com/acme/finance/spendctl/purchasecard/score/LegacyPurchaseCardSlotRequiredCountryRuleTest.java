package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPurchaseCardSlotRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        LegacyPurchaseCardSlotRequiredCountryRule rule = new LegacyPurchaseCardSlotRequiredCountryRule("legacy purchase card slot needs an entry");
        LegacyPurchaseCardSlot item = LegacyPurchaseCardSlots.newLegacyPurchaseCardSlot("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
