package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityReviewRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        LiquidityReviewRequiredRegionRule rule = new LiquidityReviewRequiredRegionRule("liquidity review needs a value");
        LiquidityReview item = LiquidityReviews.newLiquidityReview("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
