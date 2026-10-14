package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ScenarioSummaryNameLengthRule rule = new ScenarioSummaryNameLengthRule(32);
        ScenarioSummary item = ScenarioSummaries.newScenarioSummary("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
