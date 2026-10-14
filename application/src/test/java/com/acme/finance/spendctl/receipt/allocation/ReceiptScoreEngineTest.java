package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptScoreEngine engine = ReceiptScoreEngines.defaultReceiptScoreEngine(Flags.newRegistry());
        ReceiptScore item = ReceiptScores.newReceiptScore("code-912", "name-256");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
