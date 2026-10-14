package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScenarioScheduleRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        DefaultScenarioScheduleRequiredSegmentRule rule = new DefaultScenarioScheduleRequiredSegmentRule("default scenario schedule needs a value");
        DefaultScenarioSchedule item = DefaultScenarioSchedules.newDefaultScenarioSchedule("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
