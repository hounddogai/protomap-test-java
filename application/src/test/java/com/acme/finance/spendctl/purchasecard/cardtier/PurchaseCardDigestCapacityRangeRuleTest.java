package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardDigestCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        PurchaseCardDigestCapacityRangeRule rule = new PurchaseCardDigestCapacityRangeRule(120, 120);
        PurchaseCardDigest item = PurchaseCardDigests.newPurchaseCardDigest("x", "y");
        item.setCapacity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
