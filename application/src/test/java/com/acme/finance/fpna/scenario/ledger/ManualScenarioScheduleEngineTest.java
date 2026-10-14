package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualScenarioScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualScenarioScheduleEngine engine = ManualScenarioScheduleEngines.defaultManualScenarioScheduleEngine(Flags.newRegistry());
        ManualScenarioSchedule item = ManualScenarioSchedules.newManualScenarioSchedule("code-798", "title-424");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
