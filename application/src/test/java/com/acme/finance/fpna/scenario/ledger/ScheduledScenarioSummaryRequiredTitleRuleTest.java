package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledScenarioSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduledScenarioSummaryRequiredTitleRule rule = new ScheduledScenarioSummaryRequiredTitleRule("scheduled scenario summary needs this field");
        ScheduledScenarioSummary item = ScheduledScenarioSummaries.newScheduledScenarioSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
