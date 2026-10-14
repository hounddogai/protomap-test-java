package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAmortizationSummaryRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CappedAmortizationSummaryRequiredSummaryRule rule = new CappedAmortizationSummaryRequiredSummaryRule("capped amortization summary needs a value");
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
