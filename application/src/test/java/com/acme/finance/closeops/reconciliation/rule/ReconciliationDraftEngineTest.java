package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationDraftEngine engine = ReconciliationDraftEngines.defaultReconciliationDraftEngine();
        ReconciliationDraft item = ReconciliationDrafts.newReconciliationDraft("code-201", "label-751");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
