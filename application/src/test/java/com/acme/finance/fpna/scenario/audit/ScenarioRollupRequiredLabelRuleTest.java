package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioRollupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScenarioRollupRequiredLabelRule rule = new ScenarioRollupRequiredLabelRule("scenario rollup needs this field");
        ScenarioRollup item = ScenarioRollups.newScenarioRollup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
