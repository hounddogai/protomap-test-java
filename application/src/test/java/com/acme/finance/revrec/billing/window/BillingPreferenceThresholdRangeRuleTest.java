package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingPreferenceThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        BillingPreferenceThresholdRangeRule rule = new BillingPreferenceThresholdRangeRule(8.8, 487.1);
        BillingPreference item = BillingPreferences.newBillingPreference("x", "y");
        item.setThreshold(488.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
