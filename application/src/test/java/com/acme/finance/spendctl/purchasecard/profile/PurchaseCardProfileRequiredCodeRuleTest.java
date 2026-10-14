package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PurchaseCardProfileRequiredCodeRule rule = new PurchaseCardProfileRequiredCodeRule("purchase card profile needs this field");
        PurchaseCardProfile item = PurchaseCardProfiles.newPurchaseCardProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
