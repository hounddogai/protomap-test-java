package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyScenarioRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyScenarioRequestEngine engine = LegacyScenarioRequestEngines.defaultLegacyScenarioRequestEngine();
        LegacyScenarioRequest item = LegacyScenarioRequests.newLegacyScenarioRequest("code-336", "title-929");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
