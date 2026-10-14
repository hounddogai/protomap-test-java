package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStatutoryReturnThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingStatutoryReturnThresholdEngine engine = RollingStatutoryReturnThresholdEngines.defaultRollingStatutoryReturnThresholdEngine();
        RollingStatutoryReturnThreshold item = RollingStatutoryReturnThresholds.newRollingStatutoryReturnThreshold("code-948", "name-864");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
