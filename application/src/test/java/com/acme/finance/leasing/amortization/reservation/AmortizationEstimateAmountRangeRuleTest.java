package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationEstimateAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        AmortizationEstimateAmountRangeRule rule = new AmortizationEstimateAmountRangeRule(9.2, 421.9);
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("x", "y");
        item.setAmount(423.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
