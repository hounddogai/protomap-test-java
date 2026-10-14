package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPurchaseCardAssignmentEngine engine = BatchedPurchaseCardAssignmentEngines.defaultBatchedPurchaseCardAssignmentEngine();
        BatchedPurchaseCardAssignment item = BatchedPurchaseCardAssignments.newBatchedPurchaseCardAssignment("code-313", "title-971");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
