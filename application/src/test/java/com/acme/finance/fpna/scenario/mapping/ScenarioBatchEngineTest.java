package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScenarioBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioBatchEngine engine = ScenarioBatchEngines.defaultScenarioBatchEngine(Flags.newRegistry());
        ScenarioBatch item = ScenarioBatches.newScenarioBatch("code-109", "label-268");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
