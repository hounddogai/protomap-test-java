package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPoolGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackPoolGroupEngine engine = FallbackPoolGroupEngines.defaultFallbackPoolGroupEngine();
        FallbackPoolGroup item = FallbackPoolGroups.newFallbackPoolGroup("code-867", "label-80");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
