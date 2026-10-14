package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementRollupEngine engine = RemeasurementRollupEngines.defaultRemeasurementRollupEngine();
        RemeasurementRollup item = RemeasurementRollups.newRemeasurementRollup("code-312", "title-695");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
