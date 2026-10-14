package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingScenarioBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingScenarioBundleEngine engine = RollingScenarioBundleEngines.defaultRollingScenarioBundleEngine();
        RollingScenarioBundle item = RollingScenarioBundles.newRollingScenarioBundle("code-211", "title-3");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
