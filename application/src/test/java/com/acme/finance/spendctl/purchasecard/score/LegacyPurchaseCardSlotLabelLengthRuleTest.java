package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPurchaseCardSlotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LegacyPurchaseCardSlotLabelLengthRule rule = new LegacyPurchaseCardSlotLabelLengthRule(120);
        LegacyPurchaseCardSlot item = LegacyPurchaseCardSlots.newLegacyPurchaseCardSlot("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
