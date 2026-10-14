package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingScenarioMilestoneRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RollingScenarioMilestoneRequiredLabelRule rule = new RollingScenarioMilestoneRequiredLabelRule("rolling scenario milestone needs this field");
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
