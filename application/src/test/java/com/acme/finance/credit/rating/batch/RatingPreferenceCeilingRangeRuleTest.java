package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingPreferenceCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        RatingPreferenceCeilingRangeRule rule = new RatingPreferenceCeilingRangeRule(4.5, 617.9);
        RatingPreference item = RatingPreferences.newRatingPreference("x", "y");
        item.setCeiling(619.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
