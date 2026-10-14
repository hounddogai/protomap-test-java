package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientAmortizationSummaryMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        LenientAmortizationSummaryMinimumRangeRule rule = new LenientAmortizationSummaryMinimumRangeRule(5.3, 3612.9);
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("x", "y");
        item.setMinimum(3614.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
