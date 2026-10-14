package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPurchaseCardPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultPurchaseCardPreferenceLabelLengthRule rule = new DefaultPurchaseCardPreferenceLabelLengthRule(120);
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
