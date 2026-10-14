package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardProfileExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        PurchaseCardProfileExternalRefLengthRule rule = new PurchaseCardProfileExternalRefLengthRule(80);
        PurchaseCardProfile item = PurchaseCardProfiles.newPurchaseCardProfile("x", "y");
        item.setExternalRef("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
