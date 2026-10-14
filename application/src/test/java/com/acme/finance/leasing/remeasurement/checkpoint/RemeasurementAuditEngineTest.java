package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementAuditEngine engine = RemeasurementAuditEngines.defaultRemeasurementAuditEngine();
        RemeasurementAudit item = RemeasurementAudits.newRemeasurementAudit("code-492", "name-681");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
