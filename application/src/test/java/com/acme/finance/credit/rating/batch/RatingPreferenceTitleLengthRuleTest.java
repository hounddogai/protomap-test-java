package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingPreferenceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RatingPreferenceTitleLengthRule rule = new RatingPreferenceTitleLengthRule(80);
        RatingPreference item = RatingPreferences.newRatingPreference("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
