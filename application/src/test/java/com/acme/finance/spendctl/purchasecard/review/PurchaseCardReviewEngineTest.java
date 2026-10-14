package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardReviewEngine engine = PurchaseCardReviewEngines.defaultPurchaseCardReviewEngine(Flags.newRegistry());
        PurchaseCardReview item = PurchaseCardReviews.newPurchaseCardReview("code-669", "name-962");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
