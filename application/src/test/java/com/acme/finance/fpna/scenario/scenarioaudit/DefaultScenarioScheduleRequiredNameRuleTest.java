package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScenarioScheduleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DefaultScenarioScheduleRequiredNameRule rule = new DefaultScenarioScheduleRequiredNameRule("default scenario schedule needs a value");
        DefaultScenarioSchedule item = DefaultScenarioSchedules.newDefaultScenarioSchedule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
