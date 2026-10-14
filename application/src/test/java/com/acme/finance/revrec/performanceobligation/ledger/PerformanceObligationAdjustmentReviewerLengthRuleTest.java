package com.acme.finance.revrec.performanceobligation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationAdjustmentReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        PerformanceObligationAdjustmentReviewerLengthRule rule = new PerformanceObligationAdjustmentReviewerLengthRule(1000);
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("x", "y");
        item.setReviewer("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
