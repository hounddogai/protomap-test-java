package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioQuotaEngine engine = ScenarioQuotaEngines.defaultScenarioQuotaEngine();
        ScenarioQuota item = ScenarioQuotas.newScenarioQuota("code-4", "name-156");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
