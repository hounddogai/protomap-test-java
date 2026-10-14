package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScenarioScheduleRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        DefaultScenarioScheduleRequiredCountryRule rule = new DefaultScenarioScheduleRequiredCountryRule("default scenario schedule needs an entry");
        DefaultScenarioSchedule item = DefaultScenarioSchedules.newDefaultScenarioSchedule("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
