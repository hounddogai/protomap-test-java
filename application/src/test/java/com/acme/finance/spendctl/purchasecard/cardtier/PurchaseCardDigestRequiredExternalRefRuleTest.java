package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardDigestRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        PurchaseCardDigestRequiredExternalRefRule rule = new PurchaseCardDigestRequiredExternalRefRule("purchase card digest needs an entry");
        PurchaseCardDigest item = PurchaseCardDigests.newPurchaseCardDigest("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
