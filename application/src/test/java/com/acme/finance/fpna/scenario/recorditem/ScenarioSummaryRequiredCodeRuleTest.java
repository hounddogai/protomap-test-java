package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScenarioSummaryRequiredCodeRule rule = new ScenarioSummaryRequiredCodeRule("scenario summary needs an entry");
        ScenarioSummary item = ScenarioSummaries.newScenarioSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
