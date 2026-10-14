package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackRemeasurementDigestEngine engine = FallbackRemeasurementDigestEngines.defaultFallbackRemeasurementDigestEngine();
        FallbackRemeasurementDigest item = FallbackRemeasurementDigests.newFallbackRemeasurementDigest("code-462", "label-861");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
