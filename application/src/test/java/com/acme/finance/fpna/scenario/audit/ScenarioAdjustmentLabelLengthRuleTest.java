package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioAdjustmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScenarioAdjustmentLabelLengthRule rule = new ScenarioAdjustmentLabelLengthRule(255);
        ScenarioAdjustment item = ScenarioAdjustments.newScenarioAdjustment("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
