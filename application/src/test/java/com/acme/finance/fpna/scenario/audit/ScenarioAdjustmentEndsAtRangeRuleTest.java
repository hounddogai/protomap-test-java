package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioAdjustmentEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ScenarioAdjustmentEndsAtRangeRule rule = new ScenarioAdjustmentEndsAtRangeRule(120, 3600);
        ScenarioAdjustment item = ScenarioAdjustments.newScenarioAdjustment("x", "y");
        item.setEndsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
