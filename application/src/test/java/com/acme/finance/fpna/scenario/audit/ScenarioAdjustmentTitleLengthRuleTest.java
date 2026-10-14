package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioAdjustmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScenarioAdjustmentTitleLengthRule rule = new ScenarioAdjustmentTitleLengthRule(3600);
        ScenarioAdjustment item = ScenarioAdjustments.newScenarioAdjustment("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
