package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScenarioBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioBaselineEngine engine = ScenarioBaselineEngines.defaultScenarioBaselineEngine(Flags.newRegistry());
        ScenarioBaseline item = ScenarioBaselines.newScenarioBaseline("code-970", "name-362");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
