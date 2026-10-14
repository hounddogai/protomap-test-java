package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScenarioScheduleRequiredCodeRule rule = new ScenarioScheduleRequiredCodeRule("scenario schedule needs a value");
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
