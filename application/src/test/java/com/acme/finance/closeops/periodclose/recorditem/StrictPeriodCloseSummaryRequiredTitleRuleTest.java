package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPeriodCloseSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictPeriodCloseSummaryRequiredTitleRule rule = new StrictPeriodCloseSummaryRequiredTitleRule("strict period close summary needs a value");
        StrictPeriodCloseSummary item = StrictPeriodCloseSummaries.newStrictPeriodCloseSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
