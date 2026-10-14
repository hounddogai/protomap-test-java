package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPurchaseCardSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyPurchaseCardSlotRequiredCodeRule rule = new LegacyPurchaseCardSlotRequiredCodeRule("legacy purchase card slot needs a value");
        LegacyPurchaseCardSlot item = LegacyPurchaseCardSlots.newLegacyPurchaseCardSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
