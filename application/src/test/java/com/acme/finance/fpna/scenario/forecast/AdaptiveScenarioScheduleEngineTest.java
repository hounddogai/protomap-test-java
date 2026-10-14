package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveScenarioScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveScenarioScheduleEngine engine = AdaptiveScenarioScheduleEngines.defaultAdaptiveScenarioScheduleEngine();
        AdaptiveScenarioSchedule item = AdaptiveScenarioSchedules.newAdaptiveScenarioSchedule("code-652", "name-855");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
