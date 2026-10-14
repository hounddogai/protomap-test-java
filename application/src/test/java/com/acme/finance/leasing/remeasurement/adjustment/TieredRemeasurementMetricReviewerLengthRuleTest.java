package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRemeasurementMetricReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        TieredRemeasurementMetricReviewerLengthRule rule = new TieredRemeasurementMetricReviewerLengthRule(64);
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("x", "y");
        item.setReviewer("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
