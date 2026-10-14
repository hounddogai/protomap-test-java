package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardManifestCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        PurchaseCardManifestCostRangeRule rule = new PurchaseCardManifestCostRangeRule(9.3, 3799.7);
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("x", "y");
        item.setCost(3801.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
