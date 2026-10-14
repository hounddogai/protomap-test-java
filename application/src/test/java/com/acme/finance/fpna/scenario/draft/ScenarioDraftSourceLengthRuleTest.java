package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioDraftSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        ScenarioDraftSourceLengthRule rule = new ScenarioDraftSourceLengthRule(80);
        ScenarioDraft item = ScenarioDrafts.newScenarioDraft("x", "y");
        item.setSource("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
