package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseSummaryOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PeriodCloseSummaryOwnerIdLengthRule rule = new PeriodCloseSummaryOwnerIdLengthRule(120);
        PeriodCloseSummary item = PeriodCloseSummaries.newPeriodCloseSummary("x", "y");
        item.setOwnerId("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
