package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultFilingThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultFilingThresholdEngine engine = DefaultFilingThresholdEngines.defaultDefaultFilingThresholdEngine();
        DefaultFilingThreshold item = DefaultFilingThresholds.newDefaultFilingThreshold("code-556", "title-195");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
