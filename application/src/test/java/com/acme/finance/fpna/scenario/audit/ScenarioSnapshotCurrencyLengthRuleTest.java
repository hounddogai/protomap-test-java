package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioSnapshotCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        ScenarioSnapshotCurrencyLengthRule rule = new ScenarioSnapshotCurrencyLengthRule(32);
        ScenarioSnapshot item = ScenarioSnapshots.newScenarioSnapshot("x", "y");
        item.setCurrency("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
