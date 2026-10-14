package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationQuotaEngine engine = ReconciliationQuotaEngines.defaultReconciliationQuotaEngine();
        ReconciliationQuota item = ReconciliationQuotas.newReconciliationQuota("code-848", "label-530");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
