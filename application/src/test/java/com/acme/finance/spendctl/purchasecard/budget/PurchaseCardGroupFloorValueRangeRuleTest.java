package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardGroupFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        PurchaseCardGroupFloorValueRangeRule rule = new PurchaseCardGroupFloorValueRangeRule(6.7, 567.1);
        PurchaseCardGroup item = PurchaseCardGroups.newPurchaseCardGroup("x", "y");
        item.setFloorValue(568.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
