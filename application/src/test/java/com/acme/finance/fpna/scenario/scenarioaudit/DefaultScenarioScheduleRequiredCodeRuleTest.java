package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScenarioScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultScenarioScheduleRequiredCodeRule rule = new DefaultScenarioScheduleRequiredCodeRule("default scenario schedule needs an entry");
        DefaultScenarioSchedule item = DefaultScenarioSchedules.newDefaultScenarioSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
