package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScenarioSlotRequiredNameRule rule = new ScenarioSlotRequiredNameRule("scenario slot needs a value");
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
