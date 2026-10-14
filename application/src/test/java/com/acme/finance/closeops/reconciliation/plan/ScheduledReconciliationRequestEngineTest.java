package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledReconciliationRequestEngine engine = ScheduledReconciliationRequestEngines.defaultScheduledReconciliationRequestEngine();
        ScheduledReconciliationRequest item = ScheduledReconciliationRequests.newScheduledReconciliationRequest("code-961", "title-148");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
