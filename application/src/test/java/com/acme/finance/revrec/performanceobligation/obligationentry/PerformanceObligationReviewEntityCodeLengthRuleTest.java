package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationReviewEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        PerformanceObligationReviewEntityCodeLengthRule rule = new PerformanceObligationReviewEntityCodeLengthRule(120);
        PerformanceObligationReview item = PerformanceObligationReviews.newPerformanceObligationReview("x", "y");
        item.setEntityCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
