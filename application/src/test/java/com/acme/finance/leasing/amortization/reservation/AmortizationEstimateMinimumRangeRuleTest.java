package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationEstimateMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        AmortizationEstimateMinimumRangeRule rule = new AmortizationEstimateMinimumRangeRule(9.6, 4185.6);
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("x", "y");
        item.setMinimum(4187.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
