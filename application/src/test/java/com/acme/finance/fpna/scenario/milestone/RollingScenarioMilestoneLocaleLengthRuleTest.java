package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingScenarioMilestoneLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        RollingScenarioMilestoneLocaleLengthRule rule = new RollingScenarioMilestoneLocaleLengthRule(120);
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("x", "y");
        item.setLocale("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
