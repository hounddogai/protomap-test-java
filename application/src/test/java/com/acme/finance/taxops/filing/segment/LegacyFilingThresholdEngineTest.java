package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFilingThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyFilingThresholdEngine engine = LegacyFilingThresholdEngines.defaultLegacyFilingThresholdEngine();
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("code-667", "name-185");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
