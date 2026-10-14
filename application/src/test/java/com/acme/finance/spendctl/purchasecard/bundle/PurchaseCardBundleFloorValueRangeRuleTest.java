package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardBundleFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        PurchaseCardBundleFloorValueRangeRule rule = new PurchaseCardBundleFloorValueRangeRule(1.1, 4675.6);
        PurchaseCardBundle item = PurchaseCardBundles.newPurchaseCardBundle("x", "y");
        item.setFloorValue(4677.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
