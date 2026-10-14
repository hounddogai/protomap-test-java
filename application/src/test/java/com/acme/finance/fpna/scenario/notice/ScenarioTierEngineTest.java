package com.acme.finance.fpna.scenario.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScenarioTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioTierEngine engine = ScenarioTierEngines.defaultScenarioTierEngine(Flags.newRegistry());
        ScenarioTier item = ScenarioTiers.newScenarioTier("code-777", "label-366");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
