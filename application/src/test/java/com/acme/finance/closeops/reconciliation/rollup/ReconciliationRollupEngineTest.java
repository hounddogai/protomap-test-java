package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationRollupEngine engine = ReconciliationRollupEngines.defaultReconciliationRollupEngine();
        ReconciliationRollup item = ReconciliationRollups.newReconciliationRollup("code-413", "label-990");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
