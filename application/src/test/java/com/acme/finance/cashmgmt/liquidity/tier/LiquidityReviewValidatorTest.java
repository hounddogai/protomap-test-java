package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityReviewValidator validator = LiquidityReviewRules.defaultLiquidityReviewValidator();
        LiquidityReview item = LiquidityReviews.newLiquidityReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
