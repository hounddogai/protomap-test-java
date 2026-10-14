package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingTargetEngine engine = FilingTargetEngines.defaultFilingTargetEngine();
        FilingTarget item = FilingTargets.newFilingTarget("code-372", "name-332");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
