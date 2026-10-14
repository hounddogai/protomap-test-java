package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardManifestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PurchaseCardManifestLabelLengthRule rule = new PurchaseCardManifestLabelLengthRule(32);
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
