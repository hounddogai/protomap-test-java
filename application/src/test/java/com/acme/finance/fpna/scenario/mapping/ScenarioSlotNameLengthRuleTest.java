package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioSlotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ScenarioSlotNameLengthRule rule = new ScenarioSlotNameLengthRule(86400);
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
