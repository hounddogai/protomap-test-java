package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAmortizationSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedAmortizationSummaryRequiredCodeRule rule = new CappedAmortizationSummaryRequiredCodeRule("capped amortization summary needs an entry");
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
