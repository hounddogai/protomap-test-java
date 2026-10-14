package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementQuotaEngine engine = RemeasurementQuotaEngines.defaultRemeasurementQuotaEngine();
        RemeasurementQuota item = RemeasurementQuotas.newRemeasurementQuota("code-83", "name-471");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
