package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingBatchLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RatingBatchLabelLengthRule rule = new RatingBatchLabelLengthRule(3600);
        RatingBatch item = RatingBatches.newRatingBatch("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
