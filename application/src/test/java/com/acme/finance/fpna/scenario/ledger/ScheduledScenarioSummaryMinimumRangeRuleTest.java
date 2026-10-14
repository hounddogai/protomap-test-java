package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledScenarioSummaryMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ScheduledScenarioSummaryMinimumRangeRule rule = new ScheduledScenarioSummaryMinimumRangeRule(3.6, 1671.2);
        ScheduledScenarioSummary item = ScheduledScenarioSummaries.newScheduledScenarioSummary("x", "y");
        item.setMinimum(1672.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
