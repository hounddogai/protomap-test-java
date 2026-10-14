package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AmortizationSummaryCodeLengthRule rule = new AmortizationSummaryCodeLengthRule(120);
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
