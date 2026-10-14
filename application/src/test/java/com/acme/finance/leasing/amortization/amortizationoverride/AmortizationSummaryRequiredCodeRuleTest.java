package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AmortizationSummaryRequiredCodeRule rule = new AmortizationSummaryRequiredCodeRule("amortization summary needs an entry");
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
