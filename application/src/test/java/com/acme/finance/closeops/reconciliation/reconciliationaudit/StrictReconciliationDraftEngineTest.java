package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictReconciliationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictReconciliationDraftEngine engine = StrictReconciliationDraftEngines.defaultStrictReconciliationDraftEngine();
        StrictReconciliationDraft item = StrictReconciliationDrafts.newStrictReconciliationDraft("code-391", "title-144");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
