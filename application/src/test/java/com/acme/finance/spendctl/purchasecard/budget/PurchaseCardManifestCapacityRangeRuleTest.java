package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardManifestCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        PurchaseCardManifestCapacityRangeRule rule = new PurchaseCardManifestCapacityRangeRule(120, 1000);
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
