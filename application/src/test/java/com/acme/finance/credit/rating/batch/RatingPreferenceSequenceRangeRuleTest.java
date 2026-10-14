package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingPreferenceSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        RatingPreferenceSequenceRangeRule rule = new RatingPreferenceSequenceRangeRule(255, 1000);
        RatingPreference item = RatingPreferences.newRatingPreference("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
