package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioSlotVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ScenarioSlotVersionRangeRule rule = new ScenarioSlotVersionRangeRule(255, 86400);
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
