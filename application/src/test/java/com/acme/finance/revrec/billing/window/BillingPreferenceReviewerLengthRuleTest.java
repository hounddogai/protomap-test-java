package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingPreferenceReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        BillingPreferenceReviewerLengthRule rule = new BillingPreferenceReviewerLengthRule(16);
        BillingPreference item = BillingPreferences.newBillingPreference("x", "y");
        item.setReviewer("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
