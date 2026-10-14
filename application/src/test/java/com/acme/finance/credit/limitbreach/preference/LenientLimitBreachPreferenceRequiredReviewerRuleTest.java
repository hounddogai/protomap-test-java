package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientLimitBreachPreferenceRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        LenientLimitBreachPreferenceRequiredReviewerRule rule = new LenientLimitBreachPreferenceRequiredReviewerRule("lenient limit breach preference needs an entry");
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
