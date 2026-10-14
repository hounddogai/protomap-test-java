package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavReviewFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        NavReviewFloorValueRangeRule rule = new NavReviewFloorValueRangeRule(1.0, 1985.9);
        NavReview item = NavReviews.newNavReview("x", "y");
        item.setFloorValue(1987.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
