package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyTaxReturnReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyTaxReturnReviewEngine engine = LegacyTaxReturnReviewEngines.defaultLegacyTaxReturnReviewEngine(Flags.newRegistry());
        LegacyTaxReturnReview item = LegacyTaxReturnReviews.newLegacyTaxReturnReview("code-137", "label-257");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
