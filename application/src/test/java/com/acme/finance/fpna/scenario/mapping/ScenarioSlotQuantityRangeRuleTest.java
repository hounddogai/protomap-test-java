package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioSlotQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ScenarioSlotQuantityRangeRule rule = new ScenarioSlotQuantityRangeRule(32, 3600);
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
