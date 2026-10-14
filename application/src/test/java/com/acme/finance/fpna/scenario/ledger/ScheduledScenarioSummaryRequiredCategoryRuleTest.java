package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledScenarioSummaryRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ScheduledScenarioSummaryRequiredCategoryRule rule = new ScheduledScenarioSummaryRequiredCategoryRule("scheduled scenario summary needs an entry");
        ScheduledScenarioSummary item = ScheduledScenarioSummaries.newScheduledScenarioSummary("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
