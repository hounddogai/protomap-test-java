package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationEntryEngine engine = ReconciliationEntryEngines.defaultReconciliationEntryEngine();
        ReconciliationEntry item = ReconciliationEntries.newReconciliationEntry("code-916", "label-652");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
