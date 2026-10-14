package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledScenarioSummaryScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        ScheduledScenarioSummaryScoreRangeRule rule = new ScheduledScenarioSummaryScoreRangeRule(6.0, 4328.5);
        ScheduledScenarioSummary item = ScheduledScenarioSummaries.newScheduledScenarioSummary("x", "y");
        item.setScore(4330.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
