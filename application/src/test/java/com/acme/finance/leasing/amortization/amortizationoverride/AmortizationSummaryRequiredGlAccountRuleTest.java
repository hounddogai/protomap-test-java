package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationSummaryRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        AmortizationSummaryRequiredGlAccountRule rule = new AmortizationSummaryRequiredGlAccountRule("amortization summary needs a value");
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
