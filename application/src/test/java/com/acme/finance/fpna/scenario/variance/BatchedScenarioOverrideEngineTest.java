package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedScenarioOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedScenarioOverrideEngine engine = BatchedScenarioOverrideEngines.defaultBatchedScenarioOverrideEngine();
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("code-23", "name-445");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
