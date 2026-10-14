package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioSnapshotRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        ScenarioSnapshotRequiredDescriptionRule rule = new ScenarioSnapshotRequiredDescriptionRule("scenario snapshot needs a value");
        ScenarioSnapshot item = ScenarioSnapshots.newScenarioSnapshot("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
