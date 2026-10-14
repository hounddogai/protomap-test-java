package com.acme.finance.taxops.withholding.withholdingreview;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredWithholdingReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredWithholdingReviewEngine engine = TieredWithholdingReviewEngines.defaultTieredWithholdingReviewEngine(Flags.newRegistry());
        TieredWithholdingReview item = TieredWithholdingReviews.newTieredWithholdingReview("code-850", "name-645");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
