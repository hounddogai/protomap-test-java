package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AccrualSummaryNameLengthRule rule = new AccrualSummaryNameLengthRule(3600);
        AccrualSummary item = AccrualSummaries.newAccrualSummary("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
