package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseSummaryRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PeriodCloseSummaryRequiredOwnerIdRule rule = new PeriodCloseSummaryRequiredOwnerIdRule("period close summary needs this field");
        PeriodCloseSummary item = PeriodCloseSummaries.newPeriodCloseSummary("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
