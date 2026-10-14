package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualPurchaseCardSlotRequiredCodeRule rule = new ManualPurchaseCardSlotRequiredCodeRule("manual purchase card slot needs an entry");
        ManualPurchaseCardSlot item = ManualPurchaseCardSlots.newManualPurchaseCardSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
