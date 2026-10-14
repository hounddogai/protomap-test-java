package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCovenantThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictCovenantThresholdEngine engine = StrictCovenantThresholdEngines.defaultStrictCovenantThresholdEngine();
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("code-32", "name-687");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
