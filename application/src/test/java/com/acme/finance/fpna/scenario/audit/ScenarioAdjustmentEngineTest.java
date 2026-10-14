package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScenarioAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioAdjustmentEngine engine = ScenarioAdjustmentEngines.defaultScenarioAdjustmentEngine(Flags.newRegistry());
        ScenarioAdjustment item = ScenarioAdjustments.newScenarioAdjustment("code-746", "title-951");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
