package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AccrualSummaryCodeLengthRule rule = new AccrualSummaryCodeLengthRule(16);
        AccrualSummary item = AccrualSummaries.newAccrualSummary("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
