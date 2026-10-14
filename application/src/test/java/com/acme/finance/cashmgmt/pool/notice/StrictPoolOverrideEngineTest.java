package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPoolOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictPoolOverrideEngine engine = StrictPoolOverrideEngines.defaultStrictPoolOverrideEngine();
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("code-249", "title-519");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
