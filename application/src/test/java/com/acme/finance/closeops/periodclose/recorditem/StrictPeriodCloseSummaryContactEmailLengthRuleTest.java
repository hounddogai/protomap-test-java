package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPeriodCloseSummaryContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        StrictPeriodCloseSummaryContactEmailLengthRule rule = new StrictPeriodCloseSummaryContactEmailLengthRule(3600);
        StrictPeriodCloseSummary item = StrictPeriodCloseSummaries.newStrictPeriodCloseSummary("x", "y");
        item.setContactEmail("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
