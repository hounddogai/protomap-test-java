package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPurchaseCardPreferenceSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        DefaultPurchaseCardPreferenceSequenceRangeRule rule = new DefaultPurchaseCardPreferenceSequenceRangeRule(64, 64);
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("x", "y");
        item.setSequence(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
