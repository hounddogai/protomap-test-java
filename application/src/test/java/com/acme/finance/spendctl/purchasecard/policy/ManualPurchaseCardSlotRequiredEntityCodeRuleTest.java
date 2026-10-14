package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardSlotRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        ManualPurchaseCardSlotRequiredEntityCodeRule rule = new ManualPurchaseCardSlotRequiredEntityCodeRule("manual purchase card slot needs a value");
        ManualPurchaseCardSlot item = ManualPurchaseCardSlots.newManualPurchaseCardSlot("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
