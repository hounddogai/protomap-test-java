package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureThresholdReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        ExposureThresholdReviewerLengthRule rule = new ExposureThresholdReviewerLengthRule(86400);
        ExposureThreshold item = ExposureThresholds.newExposureThreshold("x", "y");
        item.setReviewer("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
