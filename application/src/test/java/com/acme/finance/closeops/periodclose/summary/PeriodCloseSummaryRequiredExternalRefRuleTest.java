package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseSummaryRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        PeriodCloseSummaryRequiredExternalRefRule rule = new PeriodCloseSummaryRequiredExternalRefRule("period close summary needs this field");
        PeriodCloseSummary item = PeriodCloseSummaries.newPeriodCloseSummary("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
