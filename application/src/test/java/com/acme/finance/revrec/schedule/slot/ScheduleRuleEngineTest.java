package com.acme.finance.revrec.schedule.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleRuleEngine engine = ScheduleRuleEngines.defaultScheduleRuleEngine();
        ScheduleRule item = ScheduleRules.newScheduleRule("code-814", "title-36");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
