package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingScenarioMilestoneScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        RollingScenarioMilestoneScoreRangeRule rule = new RollingScenarioMilestoneScoreRangeRule(9.9, 4336.9);
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("x", "y");
        item.setScore(4338.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
