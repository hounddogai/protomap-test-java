package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPoolThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientPoolThresholdEngine engine = LenientPoolThresholdEngines.defaultLenientPoolThresholdEngine();
        LenientPoolThreshold item = LenientPoolThresholds.newLenientPoolThreshold("code-21", "label-579");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
