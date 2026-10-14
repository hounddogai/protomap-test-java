package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingBatchCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        RatingBatchCountryLengthRule rule = new RatingBatchCountryLengthRule(3600);
        RatingBatch item = RatingBatches.newRatingBatch("x", "y");
        item.setCountry("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
