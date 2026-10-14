package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScenarioThresholdCodeLengthRule rule = new ScenarioThresholdCodeLengthRule(86400);
        ScenarioThreshold item = ScenarioThresholds.newScenarioThreshold("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
