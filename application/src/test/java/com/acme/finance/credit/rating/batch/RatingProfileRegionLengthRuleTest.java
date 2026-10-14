package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingProfileRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        RatingProfileRegionLengthRule rule = new RatingProfileRegionLengthRule(255);
        RatingProfile item = RatingProfiles.newRatingProfile("x", "y");
        item.setRegion("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
