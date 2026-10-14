package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioBatchRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScenarioBatchRequiredLabelRule rule = new ScenarioBatchRequiredLabelRule("scenario batch needs an entry");
        ScenarioBatch item = ScenarioBatches.newScenarioBatch("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
