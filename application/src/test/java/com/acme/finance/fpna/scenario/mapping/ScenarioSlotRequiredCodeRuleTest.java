package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScenarioSlotRequiredCodeRule rule = new ScenarioSlotRequiredCodeRule("scenario slot needs this field");
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
