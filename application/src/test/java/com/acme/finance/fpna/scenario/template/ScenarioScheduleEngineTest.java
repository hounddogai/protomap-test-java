package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScenarioScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioScheduleEngine engine = ScenarioScheduleEngines.defaultScenarioScheduleEngine(Flags.newRegistry());
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("code-154", "title-128");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
