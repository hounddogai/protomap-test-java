package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationSummaryAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        AmortizationSummaryAmountRangeRule rule = new AmortizationSummaryAmountRangeRule(6.0, 3354.1);
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("x", "y");
        item.setAmount(3355.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
