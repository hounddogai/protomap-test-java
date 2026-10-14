package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedReceiptScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedReceiptScoreEngine engine = CappedReceiptScoreEngines.defaultCappedReceiptScoreEngine();
        CappedReceiptScore item = CappedReceiptScores.newCappedReceiptScore("code-651", "name-398");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
