package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReconciliationBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationBaselineEngine engine = ReconciliationBaselineEngines.defaultReconciliationBaselineEngine(Flags.newRegistry());
        ReconciliationBaseline item = ReconciliationBaselines.newReconciliationBaseline("code-423", "name-489");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
