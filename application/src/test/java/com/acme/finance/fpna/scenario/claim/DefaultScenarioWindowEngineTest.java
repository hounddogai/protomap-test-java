package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultScenarioWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultScenarioWindowEngine engine = DefaultScenarioWindowEngines.defaultDefaultScenarioWindowEngine();
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("code-716", "name-423");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
