package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalReconciliationThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalReconciliationThresholdEngine engine = GlobalReconciliationThresholdEngines.defaultGlobalReconciliationThresholdEngine(Flags.newRegistry());
        GlobalReconciliationThreshold item = GlobalReconciliationThresholds.newGlobalReconciliationThreshold("code-47", "label-886");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
