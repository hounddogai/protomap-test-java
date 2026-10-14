package com.acme.finance.taxops.provision.provisionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictProvisionThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictProvisionThresholdEngine engine = StrictProvisionThresholdEngines.defaultStrictProvisionThresholdEngine();
        StrictProvisionThreshold item = StrictProvisionThresholds.newStrictProvisionThreshold("code-398", "name-725");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
