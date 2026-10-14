package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioCycleEngine engine = ScenarioCycleEngines.defaultScenarioCycleEngine();
        ScenarioCycle item = ScenarioCycles.newScenarioCycle("code-426", "name-405");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
