package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingScenarioMilestoneBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        RollingScenarioMilestoneBudgetRangeRule rule = new RollingScenarioMilestoneBudgetRangeRule(2.8, 1292.0);
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("x", "y");
        item.setBudget(1293.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
