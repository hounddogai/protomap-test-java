package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPurchaseCardPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultPurchaseCardPreferenceRequiredCodeRule rule = new DefaultPurchaseCardPreferenceRequiredCodeRule("default purchase card preference needs an entry");
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
