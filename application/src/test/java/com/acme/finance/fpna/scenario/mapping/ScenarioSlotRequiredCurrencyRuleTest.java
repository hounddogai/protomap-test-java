package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioSlotRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        ScenarioSlotRequiredCurrencyRule rule = new ScenarioSlotRequiredCurrencyRule("scenario slot needs a value");
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
