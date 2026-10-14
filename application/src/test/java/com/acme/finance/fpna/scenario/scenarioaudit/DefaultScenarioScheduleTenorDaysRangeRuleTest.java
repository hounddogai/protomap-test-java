package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultScenarioScheduleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        DefaultScenarioScheduleTenorDaysRangeRule rule = new DefaultScenarioScheduleTenorDaysRangeRule(255, 3600);
        DefaultScenarioSchedule item = DefaultScenarioSchedules.newDefaultScenarioSchedule("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
