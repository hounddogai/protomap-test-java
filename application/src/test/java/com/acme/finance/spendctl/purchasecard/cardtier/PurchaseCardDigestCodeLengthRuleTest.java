package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PurchaseCardDigestCodeLengthRule rule = new PurchaseCardDigestCodeLengthRule(86400);
        PurchaseCardDigest item = PurchaseCardDigests.newPurchaseCardDigest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
