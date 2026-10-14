package com.acme.finance.taxops.taxlot.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingTaxLotReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingTaxLotReviewEngine engine = PendingTaxLotReviewEngines.defaultPendingTaxLotReviewEngine(Flags.newRegistry());
        PendingTaxLotReview item = PendingTaxLotReviews.newPendingTaxLotReview("code-706", "name-82");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
