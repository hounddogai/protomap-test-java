package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioBatchMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ScenarioBatchMarginRangeRule rule = new ScenarioBatchMarginRangeRule(6.8, 1843.3);
        ScenarioBatch item = ScenarioBatches.newScenarioBatch("x", "y");
        item.setMargin(1844.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
