package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingPreferenceCodeLengthRule rule = new RatingPreferenceCodeLengthRule(64);
        RatingPreference item = RatingPreferences.newRatingPreference("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
