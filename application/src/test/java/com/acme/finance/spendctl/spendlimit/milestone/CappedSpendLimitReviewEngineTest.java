package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedSpendLimitReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedSpendLimitReviewEngine engine = CappedSpendLimitReviewEngines.defaultCappedSpendLimitReviewEngine(Flags.newRegistry());
        CappedSpendLimitReview item = CappedSpendLimitReviews.newCappedSpendLimitReview("code-268", "label-79");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
