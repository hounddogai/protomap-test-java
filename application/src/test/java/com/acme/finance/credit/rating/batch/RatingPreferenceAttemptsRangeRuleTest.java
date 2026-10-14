package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingPreferenceAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        RatingPreferenceAttemptsRangeRule rule = new RatingPreferenceAttemptsRangeRule(32, 1000);
        RatingPreference item = RatingPreferences.newRatingPreference("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
