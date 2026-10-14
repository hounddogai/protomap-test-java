package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioSummaryAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        ScenarioSummaryAmountRangeRule rule = new ScenarioSummaryAmountRangeRule(9.2, 2252.8);
        ScenarioSummary item = ScenarioSummaries.newScenarioSummary("x", "y");
        item.setAmount(2254.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
