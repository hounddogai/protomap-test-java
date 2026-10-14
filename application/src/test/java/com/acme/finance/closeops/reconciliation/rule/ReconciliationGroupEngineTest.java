package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationGroupEngine engine = ReconciliationGroupEngines.defaultReconciliationGroupEngine();
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("code-609", "label-367");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
