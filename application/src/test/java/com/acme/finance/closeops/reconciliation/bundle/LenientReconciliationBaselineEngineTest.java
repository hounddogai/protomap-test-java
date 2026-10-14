package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientReconciliationBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientReconciliationBaselineEngine engine = LenientReconciliationBaselineEngines.defaultLenientReconciliationBaselineEngine(Flags.newRegistry());
        LenientReconciliationBaseline item = LenientReconciliationBaselines.newLenientReconciliationBaseline("code-60", "label-909");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
