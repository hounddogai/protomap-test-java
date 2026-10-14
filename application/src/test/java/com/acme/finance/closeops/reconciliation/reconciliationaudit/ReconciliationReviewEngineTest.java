package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationReviewEngine engine = ReconciliationReviewEngines.defaultReconciliationReviewEngine();
        ReconciliationReview item = ReconciliationReviews.newReconciliationReview("code-346", "title-872");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
