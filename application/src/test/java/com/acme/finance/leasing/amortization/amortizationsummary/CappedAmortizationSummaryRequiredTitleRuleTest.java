package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAmortizationSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedAmortizationSummaryRequiredTitleRule rule = new CappedAmortizationSummaryRequiredTitleRule("capped amortization summary needs a value");
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
