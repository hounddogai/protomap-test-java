package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationReviewNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        TieredPerformanceObligationReviewNotesLengthRule rule = new TieredPerformanceObligationReviewNotesLengthRule(32);
        TieredPerformanceObligationReview item = TieredPerformanceObligationReviews.newTieredPerformanceObligationReview("x", "y");
        item.setNotes("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
