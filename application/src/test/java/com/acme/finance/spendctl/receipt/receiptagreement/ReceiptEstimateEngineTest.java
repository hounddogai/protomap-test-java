package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptEstimateEngine engine = ReceiptEstimateEngines.defaultReceiptEstimateEngine(Flags.newRegistry());
        ReceiptEstimate item = ReceiptEstimates.newReceiptEstimate("code-769", "title-186");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
