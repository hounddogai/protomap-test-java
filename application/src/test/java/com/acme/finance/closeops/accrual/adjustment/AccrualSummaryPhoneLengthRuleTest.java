package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualSummaryPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        AccrualSummaryPhoneLengthRule rule = new AccrualSummaryPhoneLengthRule(80);
        AccrualSummary item = AccrualSummaries.newAccrualSummary("x", "y");
        item.setPhone("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
