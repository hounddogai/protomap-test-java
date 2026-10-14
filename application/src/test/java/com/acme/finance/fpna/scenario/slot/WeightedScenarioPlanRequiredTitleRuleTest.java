package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedScenarioPlanRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedScenarioPlanRequiredTitleRule rule = new WeightedScenarioPlanRequiredTitleRule("weighted scenario plan needs an entry");
        WeightedScenarioPlan item = WeightedScenarioPlans.newWeightedScenarioPlan("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
