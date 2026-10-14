package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationReviewRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        TieredPerformanceObligationReviewRequiredPhoneRule rule = new TieredPerformanceObligationReviewRequiredPhoneRule(
                "tiered performance obligation review needs a value");
        TieredPerformanceObligationReview item = TieredPerformanceObligationReviews.newTieredPerformanceObligationReview("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
