package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioScheduleRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ScenarioScheduleRequiredCategoryRule rule = new ScenarioScheduleRequiredCategoryRule("scenario schedule needs an entry");
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
