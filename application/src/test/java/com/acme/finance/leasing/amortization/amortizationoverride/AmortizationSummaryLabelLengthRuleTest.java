package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationSummaryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AmortizationSummaryLabelLengthRule rule = new AmortizationSummaryLabelLengthRule(32);
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
