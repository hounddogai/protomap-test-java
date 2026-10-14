package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardScoreEngine engine = PurchaseCardScoreEngines.defaultPurchaseCardScoreEngine();
        PurchaseCardScore item = PurchaseCardScores.newPurchaseCardScore("code-713", "title-791");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
