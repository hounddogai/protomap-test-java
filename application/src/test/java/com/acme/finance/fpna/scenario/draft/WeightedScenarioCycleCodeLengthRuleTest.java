package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedScenarioCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedScenarioCycleCodeLengthRule rule = new WeightedScenarioCycleCodeLengthRule(86400);
        WeightedScenarioCycle item = WeightedScenarioCycles.newWeightedScenarioCycle("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
