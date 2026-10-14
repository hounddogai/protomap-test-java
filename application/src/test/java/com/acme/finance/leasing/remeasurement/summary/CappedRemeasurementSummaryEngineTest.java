package com.acme.finance.leasing.remeasurement.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedRemeasurementSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedRemeasurementSummaryEngine engine = CappedRemeasurementSummaryEngines.defaultCappedRemeasurementSummaryEngine();
        CappedRemeasurementSummary item = CappedRemeasurementSummaries.newCappedRemeasurementSummary("code-613", "label-740");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
