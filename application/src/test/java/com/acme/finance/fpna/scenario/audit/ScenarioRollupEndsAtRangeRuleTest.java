package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioRollupEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ScenarioRollupEndsAtRangeRule rule = new ScenarioRollupEndsAtRangeRule(80, 1000);
        ScenarioRollup item = ScenarioRollups.newScenarioRollup("x", "y");
        item.setEndsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
