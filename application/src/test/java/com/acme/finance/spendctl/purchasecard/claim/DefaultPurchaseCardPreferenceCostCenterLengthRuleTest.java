package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPurchaseCardPreferenceCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        DefaultPurchaseCardPreferenceCostCenterLengthRule rule = new DefaultPurchaseCardPreferenceCostCenterLengthRule(120);
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("x", "y");
        item.setCostCenter("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
