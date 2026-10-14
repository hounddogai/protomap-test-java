package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedScenarioPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedScenarioPlanEngine engine = WeightedScenarioPlanEngines.defaultWeightedScenarioPlanEngine(Flags.newRegistry());
        WeightedScenarioPlan item = WeightedScenarioPlans.newWeightedScenarioPlan("code-539", "title-247");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
