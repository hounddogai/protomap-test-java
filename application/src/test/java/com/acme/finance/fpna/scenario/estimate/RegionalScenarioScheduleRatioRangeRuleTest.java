package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalScenarioScheduleRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        RegionalScenarioScheduleRatioRangeRule rule = new RegionalScenarioScheduleRatioRangeRule(7.3, 172.2);
        RegionalScenarioSchedule item = RegionalScenarioSchedules.newRegionalScenarioSchedule("x", "y");
        item.setRatio(173.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
