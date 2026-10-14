package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioScheduleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScenarioScheduleRequiredTitleRule rule = new ScenarioScheduleRequiredTitleRule("scenario schedule needs a value");
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
