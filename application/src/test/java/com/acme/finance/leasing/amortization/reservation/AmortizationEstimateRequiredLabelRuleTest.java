package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationEstimateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AmortizationEstimateRequiredLabelRule rule = new AmortizationEstimateRequiredLabelRule("amortization estimate needs an entry");
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
