package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioThresholdWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        ScenarioThresholdWeightRangeRule rule = new ScenarioThresholdWeightRangeRule(9.0, 3954.0);
        ScenarioThreshold item = ScenarioThresholds.newScenarioThreshold("x", "y");
        item.setWeight(3955.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
