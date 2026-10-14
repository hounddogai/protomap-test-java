package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingPreferenceRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        BillingPreferenceRateRangeRule rule = new BillingPreferenceRateRangeRule(7.3, 2795.3);
        BillingPreference item = BillingPreferences.newBillingPreference("x", "y");
        item.setRate(2796.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
