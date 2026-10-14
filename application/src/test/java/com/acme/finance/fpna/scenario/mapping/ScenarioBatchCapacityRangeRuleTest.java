package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioBatchCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ScenarioBatchCapacityRangeRule rule = new ScenarioBatchCapacityRangeRule(16, 255);
        ScenarioBatch item = ScenarioBatches.newScenarioBatch("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
