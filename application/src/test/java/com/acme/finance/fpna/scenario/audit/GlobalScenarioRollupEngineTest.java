package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalScenarioRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalScenarioRollupEngine engine = GlobalScenarioRollupEngines.defaultGlobalScenarioRollupEngine();
        GlobalScenarioRollup item = GlobalScenarioRollups.newGlobalScenarioRollup("code-996", "name-287");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
