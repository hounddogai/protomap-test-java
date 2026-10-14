package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepOverrideEngine engine = SweepOverrideEngines.defaultSweepOverrideEngine();
        SweepOverride item = SweepOverrides.newSweepOverride("code-209", "title-67");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
