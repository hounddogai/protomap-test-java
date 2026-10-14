package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardManifestRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        PurchaseCardManifestRequiredChannelRule rule = new PurchaseCardManifestRequiredChannelRule("purchase card manifest needs this field");
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
