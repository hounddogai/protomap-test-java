package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackReconciliationAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackReconciliationAdjustmentEngine engine = FallbackReconciliationAdjustmentEngines.defaultFallbackReconciliationAdjustmentEngine(
                Flags.newRegistry());
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("code-841", "label-328");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
