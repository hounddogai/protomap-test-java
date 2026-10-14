package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientAmortizationSummaryRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        LenientAmortizationSummaryRevisionRangeRule rule = new LenientAmortizationSummaryRevisionRangeRule(64, 80);
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("x", "y");
        item.setRevision(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
