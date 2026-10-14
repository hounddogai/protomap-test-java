package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LiquidityReviewCodeLengthRule rule = new LiquidityReviewCodeLengthRule(16);
        LiquidityReview item = LiquidityReviews.newLiquidityReview("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
