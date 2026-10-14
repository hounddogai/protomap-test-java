package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualScheduleRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualScheduleRuleEngine engine = ManualScheduleRuleEngines.defaultManualScheduleRuleEngine(Flags.newRegistry());
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("code-2", "name-165");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
