package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingRemeasurementSummaryEngine engine = RollingRemeasurementSummaryEngines.defaultRollingRemeasurementSummaryEngine();
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("code-187", "title-940");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
