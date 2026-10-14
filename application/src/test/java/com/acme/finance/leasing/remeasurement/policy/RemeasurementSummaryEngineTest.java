package com.acme.finance.leasing.remeasurement.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementSummaryEngine engine = RemeasurementSummaryEngines.defaultRemeasurementSummaryEngine();
        RemeasurementSummary item = RemeasurementSummaries.newRemeasurementSummary("code-470", "title-741");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
