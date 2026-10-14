package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioBaselineAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ScenarioBaselineAttemptsRangeRule rule = new ScenarioBaselineAttemptsRangeRule(32, 255);
        ScenarioBaseline item = ScenarioBaselines.newScenarioBaseline("x", "y");
        item.setAttempts(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
