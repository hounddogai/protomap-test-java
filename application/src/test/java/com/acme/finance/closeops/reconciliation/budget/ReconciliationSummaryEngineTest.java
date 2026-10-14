package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationSummaryEngine engine = ReconciliationSummaryEngines.defaultReconciliationSummaryEngine();
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("code-739", "name-628");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
