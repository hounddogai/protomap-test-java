package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BillingPreferenceLabelLengthRule rule = new BillingPreferenceLabelLengthRule(1000);
        BillingPreference item = BillingPreferences.newBillingPreference("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
