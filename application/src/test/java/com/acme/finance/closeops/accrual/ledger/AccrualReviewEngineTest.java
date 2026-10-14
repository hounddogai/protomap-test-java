package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AccrualReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualReviewEngine engine = AccrualReviewEngines.defaultAccrualReviewEngine(Flags.newRegistry());
        AccrualReview item = AccrualReviews.newAccrualReview("code-304", "title-3");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
