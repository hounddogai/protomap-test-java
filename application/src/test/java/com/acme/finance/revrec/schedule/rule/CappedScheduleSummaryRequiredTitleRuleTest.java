package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedScheduleSummaryRequiredTitleRule rule = new CappedScheduleSummaryRequiredTitleRule("capped schedule summary needs this field");
        CappedScheduleSummary item = CappedScheduleSummaries.newCappedScheduleSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
