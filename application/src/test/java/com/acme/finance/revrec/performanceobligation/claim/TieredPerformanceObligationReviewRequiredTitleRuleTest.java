package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TieredPerformanceObligationReviewRequiredTitleRule rule = new TieredPerformanceObligationReviewRequiredTitleRule(
                "tiered performance obligation review needs a value");
        TieredPerformanceObligationReview item = TieredPerformanceObligationReviews.newTieredPerformanceObligationReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
