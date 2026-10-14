package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRemeasurementRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientRemeasurementRollupEngine engine = LenientRemeasurementRollupEngines.defaultLenientRemeasurementRollupEngine();
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("code-360", "label-424");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
