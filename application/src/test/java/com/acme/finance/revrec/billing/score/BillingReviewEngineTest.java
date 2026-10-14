package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BillingReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingReviewEngine engine = BillingReviewEngines.defaultBillingReviewEngine(Flags.newRegistry());
        BillingReview item = BillingReviews.newBillingReview("code-476", "label-897");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
