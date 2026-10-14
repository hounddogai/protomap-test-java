package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientAmortizationSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientAmortizationSummaryCodeLengthRule rule = new LenientAmortizationSummaryCodeLengthRule(3600);
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
