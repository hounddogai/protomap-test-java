package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalScenarioScheduleCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        RegionalScenarioScheduleCategoryLengthRule rule = new RegionalScenarioScheduleCategoryLengthRule(32);
        RegionalScenarioSchedule item = RegionalScenarioSchedules.newRegionalScenarioSchedule("x", "y");
        item.setCategory("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
