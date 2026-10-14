package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedForecastBatchReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        CappedForecastBatchReviewerLengthRule rule = new CappedForecastBatchReviewerLengthRule(32);
        CappedForecastBatch item = CappedForecastBatches.newCappedForecastBatch("x", "y");
        item.setReviewer("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
