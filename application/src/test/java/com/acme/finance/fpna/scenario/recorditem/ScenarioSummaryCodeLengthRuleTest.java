package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScenarioSummaryCodeLengthRule rule = new ScenarioSummaryCodeLengthRule(64);
        ScenarioSummary item = ScenarioSummaries.newScenarioSummary("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
