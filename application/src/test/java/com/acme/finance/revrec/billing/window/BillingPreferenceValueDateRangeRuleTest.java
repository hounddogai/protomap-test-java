package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingPreferenceValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        BillingPreferenceValueDateRangeRule rule = new BillingPreferenceValueDateRangeRule(255, 3600);
        BillingPreference item = BillingPreferences.newBillingPreference("x", "y");
        item.setValueDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
