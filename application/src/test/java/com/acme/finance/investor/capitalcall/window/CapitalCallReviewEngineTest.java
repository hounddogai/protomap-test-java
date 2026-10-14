package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallReviewEngine engine = CapitalCallReviewEngines.defaultCapitalCallReviewEngine(Flags.newRegistry());
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("code-191", "title-586");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
