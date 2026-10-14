package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PeriodCloseSummaryCodeLengthRule rule = new PeriodCloseSummaryCodeLengthRule(32);
        PeriodCloseSummary item = PeriodCloseSummaries.newPeriodCloseSummary("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
