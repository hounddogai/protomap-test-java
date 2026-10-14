package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioSnapshotEngine engine = ScenarioSnapshotEngines.defaultScenarioSnapshotEngine();
        ScenarioSnapshot item = ScenarioSnapshots.newScenarioSnapshot("code-488", "label-659");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
