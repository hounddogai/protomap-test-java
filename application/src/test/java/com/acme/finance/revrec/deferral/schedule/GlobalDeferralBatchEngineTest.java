package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalDeferralBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalDeferralBatchEngine engine = GlobalDeferralBatchEngines.defaultGlobalDeferralBatchEngine(Flags.newRegistry());
        GlobalDeferralBatch item = GlobalDeferralBatches.newGlobalDeferralBatch("code-148", "label-427");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
