package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationReviewNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PerformanceObligationReviewNameLengthRule rule = new PerformanceObligationReviewNameLengthRule(255);
        PerformanceObligationReview item = PerformanceObligationReviews.newPerformanceObligationReview("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
