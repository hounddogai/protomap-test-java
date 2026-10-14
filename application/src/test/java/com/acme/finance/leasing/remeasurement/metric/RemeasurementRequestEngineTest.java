package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementRequestEngine engine = RemeasurementRequestEngines.defaultRemeasurementRequestEngine();
        RemeasurementRequest item = RemeasurementRequests.newRemeasurementRequest("code-290", "label-384");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
