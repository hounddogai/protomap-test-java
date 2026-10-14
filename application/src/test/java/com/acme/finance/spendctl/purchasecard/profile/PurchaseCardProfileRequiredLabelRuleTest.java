package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardProfileRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PurchaseCardProfileRequiredLabelRule rule = new PurchaseCardProfileRequiredLabelRule("purchase card profile needs a value");
        PurchaseCardProfile item = PurchaseCardProfiles.newPurchaseCardProfile("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
