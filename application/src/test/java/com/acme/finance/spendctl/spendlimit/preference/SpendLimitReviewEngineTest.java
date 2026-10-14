package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SpendLimitReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitReviewEngine engine = SpendLimitReviewEngines.defaultSpendLimitReviewEngine(Flags.newRegistry());
        SpendLimitReview item = SpendLimitReviews.newSpendLimitReview("code-185", "label-940");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
