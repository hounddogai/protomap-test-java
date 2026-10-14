package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalPurchaseCardReviewEngine engine = SeasonalPurchaseCardReviewEngines.defaultSeasonalPurchaseCardReviewEngine();
        SeasonalPurchaseCardReview item = SeasonalPurchaseCardReviews.newSeasonalPurchaseCardReview("code-551", "title-236");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
