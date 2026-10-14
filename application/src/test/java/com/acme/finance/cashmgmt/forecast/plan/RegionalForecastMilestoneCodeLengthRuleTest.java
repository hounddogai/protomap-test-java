package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalForecastMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalForecastMilestoneCodeLengthRule rule = new RegionalForecastMilestoneCodeLengthRule(3600);
        RegionalForecastMilestone item = RegionalForecastMilestones.newRegionalForecastMilestone("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
