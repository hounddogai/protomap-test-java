package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingProfileInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        RatingProfileInterestRateRangeRule rule = new RatingProfileInterestRateRangeRule(0.7, 3407.4);
        RatingProfile item = RatingProfiles.newRatingProfile("x", "y");
        item.setInterestRate(3408.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
