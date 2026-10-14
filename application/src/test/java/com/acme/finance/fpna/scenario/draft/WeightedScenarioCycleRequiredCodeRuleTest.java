package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedScenarioCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedScenarioCycleRequiredCodeRule rule = new WeightedScenarioCycleRequiredCodeRule("weighted scenario cycle needs a value");
        WeightedScenarioCycle item = WeightedScenarioCycles.newWeightedScenarioCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
