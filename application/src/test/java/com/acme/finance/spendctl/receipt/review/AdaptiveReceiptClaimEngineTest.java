package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveReceiptClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveReceiptClaimEngine engine = AdaptiveReceiptClaimEngines.defaultAdaptiveReceiptClaimEngine(Flags.newRegistry());
        AdaptiveReceiptClaim item = AdaptiveReceiptClaims.newAdaptiveReceiptClaim("code-261", "label-299");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
