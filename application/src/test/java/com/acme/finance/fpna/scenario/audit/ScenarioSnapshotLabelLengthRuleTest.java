package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioSnapshotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScenarioSnapshotLabelLengthRule rule = new ScenarioSnapshotLabelLengthRule(64);
        ScenarioSnapshot item = ScenarioSnapshots.newScenarioSnapshot("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
