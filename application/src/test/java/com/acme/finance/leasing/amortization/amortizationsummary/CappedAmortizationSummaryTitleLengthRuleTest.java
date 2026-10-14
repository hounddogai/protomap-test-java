package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAmortizationSummaryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CappedAmortizationSummaryTitleLengthRule rule = new CappedAmortizationSummaryTitleLengthRule(1000);
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
