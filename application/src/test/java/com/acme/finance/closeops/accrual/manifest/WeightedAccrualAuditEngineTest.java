package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAccrualAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedAccrualAuditEngine engine = WeightedAccrualAuditEngines.defaultWeightedAccrualAuditEngine();
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("code-277", "label-656");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
