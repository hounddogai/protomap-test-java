package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolReviewRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PoolReviewRequiredNameRule rule = new PoolReviewRequiredNameRule("pool review needs an entry");
        PoolReview item = PoolReviews.newPoolReview("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
