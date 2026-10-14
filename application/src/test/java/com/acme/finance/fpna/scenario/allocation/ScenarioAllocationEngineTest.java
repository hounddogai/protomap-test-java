package com.acme.finance.fpna.scenario.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioAllocationEngine engine = ScenarioAllocationEngines.defaultScenarioAllocationEngine();
        ScenarioAllocation item = ScenarioAllocations.newScenarioAllocation("code-369", "name-619");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
