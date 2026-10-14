package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPeriodCloseAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedPeriodCloseAuditEngine engine = CappedPeriodCloseAuditEngines.defaultCappedPeriodCloseAuditEngine();
        CappedPeriodCloseAudit item = CappedPeriodCloseAudits.newCappedPeriodCloseAudit("code-770", "name-283");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
