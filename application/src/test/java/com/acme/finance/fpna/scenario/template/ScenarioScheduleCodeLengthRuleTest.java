package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScenarioScheduleCodeLengthRule rule = new ScenarioScheduleCodeLengthRule(16);
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
