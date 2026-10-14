package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPurchaseCardSlotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyPurchaseCardSlotRequiredLabelRule rule = new LegacyPurchaseCardSlotRequiredLabelRule("legacy purchase card slot needs this field");
        LegacyPurchaseCardSlot item = LegacyPurchaseCardSlots.newLegacyPurchaseCardSlot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
