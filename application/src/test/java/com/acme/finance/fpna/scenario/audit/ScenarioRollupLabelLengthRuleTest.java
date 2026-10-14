package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioRollupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScenarioRollupLabelLengthRule rule = new ScenarioRollupLabelLengthRule(32);
        ScenarioRollup item = ScenarioRollups.newScenarioRollup("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
