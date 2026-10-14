package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedScenarioCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedScenarioCycleEngine engine = WeightedScenarioCycleEngines.defaultWeightedScenarioCycleEngine(Flags.newRegistry());
        WeightedScenarioCycle item = WeightedScenarioCycles.newWeightedScenarioCycle("code-610", "label-177");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
