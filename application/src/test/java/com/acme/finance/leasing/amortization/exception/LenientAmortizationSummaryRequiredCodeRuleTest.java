package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientAmortizationSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientAmortizationSummaryRequiredCodeRule rule = new LenientAmortizationSummaryRequiredCodeRule("lenient amortization summary needs an entry");
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
