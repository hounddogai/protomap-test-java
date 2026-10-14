package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledScenarioSummaryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScheduledScenarioSummaryTitleLengthRule rule = new ScheduledScenarioSummaryTitleLengthRule(1000);
        ScheduledScenarioSummary item = ScheduledScenarioSummaries.newScheduledScenarioSummary("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
