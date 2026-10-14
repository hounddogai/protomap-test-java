package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPurchaseCardPreferenceRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        DefaultPurchaseCardPreferenceRequiredCostCenterRule rule = new DefaultPurchaseCardPreferenceRequiredCostCenterRule(
                "default purchase card preference needs a value");
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
