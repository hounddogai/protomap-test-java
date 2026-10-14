package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingScenarioMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingScenarioMilestoneRequiredCodeRule rule = new RollingScenarioMilestoneRequiredCodeRule("rolling scenario milestone needs this field");
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
