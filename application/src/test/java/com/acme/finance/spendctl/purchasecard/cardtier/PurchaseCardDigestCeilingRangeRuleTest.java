package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardDigestCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PurchaseCardDigestCeilingRangeRule rule = new PurchaseCardDigestCeilingRangeRule(3.0, 1006.0);
        PurchaseCardDigest item = PurchaseCardDigests.newPurchaseCardDigest("x", "y");
        item.setCeiling(1007.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
