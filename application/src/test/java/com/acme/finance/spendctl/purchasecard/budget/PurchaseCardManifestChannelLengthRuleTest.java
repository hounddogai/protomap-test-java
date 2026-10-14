package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardManifestChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PurchaseCardManifestChannelLengthRule rule = new PurchaseCardManifestChannelLengthRule(1000);
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("x", "y");
        item.setChannel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
