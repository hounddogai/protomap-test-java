package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingProfileTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RatingProfileTitleLengthRule rule = new RatingProfileTitleLengthRule(80);
        RatingProfile item = RatingProfiles.newRatingProfile("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
