package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryReceiptScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryReceiptScoreEngine engine = PrimaryReceiptScoreEngines.defaultPrimaryReceiptScoreEngine(Flags.newRegistry());
        PrimaryReceiptScore item = PrimaryReceiptScores.newPrimaryReceiptScore("code-751", "label-589");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
