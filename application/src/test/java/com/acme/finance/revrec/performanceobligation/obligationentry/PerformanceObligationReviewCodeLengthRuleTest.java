package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PerformanceObligationReviewCodeLengthRule rule = new PerformanceObligationReviewCodeLengthRule(16);
        PerformanceObligationReview item = PerformanceObligationReviews.newPerformanceObligationReview("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
