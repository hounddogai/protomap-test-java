package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveScenarioScheduleRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        AdaptiveScenarioScheduleRequiredContactEmailRule rule = new AdaptiveScenarioScheduleRequiredContactEmailRule("adaptive scenario schedule needs a value");
        AdaptiveScenarioSchedule item = AdaptiveScenarioSchedules.newAdaptiveScenarioSchedule("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
