package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PurchaseCardSlotRequiredTitleRule rule = new PurchaseCardSlotRequiredTitleRule("purchase card slot needs a value");
        PurchaseCardSlot item = PurchaseCardSlots.newPurchaseCardSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
