package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedScenarioPlanRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        WeightedScenarioPlanRequiredContactEmailRule rule = new WeightedScenarioPlanRequiredContactEmailRule("weighted scenario plan needs an entry");
        WeightedScenarioPlan item = WeightedScenarioPlans.newWeightedScenarioPlan("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
