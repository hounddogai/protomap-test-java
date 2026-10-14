package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientAmortizationSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LenientAmortizationSummaryRequiredTitleRule rule = new LenientAmortizationSummaryRequiredTitleRule("lenient amortization summary needs an entry");
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
