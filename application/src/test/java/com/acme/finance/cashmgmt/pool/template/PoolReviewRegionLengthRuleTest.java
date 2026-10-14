package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolReviewRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        PoolReviewRegionLengthRule rule = new PoolReviewRegionLengthRule(16);
        PoolReview item = PoolReviews.newPoolReview("x", "y");
        item.setRegion("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
