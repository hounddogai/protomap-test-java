package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquidityReviewRequiredCodeRule rule = new LiquidityReviewRequiredCodeRule("liquidity review needs an entry");
        LiquidityReview item = LiquidityReviews.newLiquidityReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
