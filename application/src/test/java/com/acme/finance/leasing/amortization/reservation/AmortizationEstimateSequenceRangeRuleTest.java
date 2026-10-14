package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationEstimateSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AmortizationEstimateSequenceRangeRule rule = new AmortizationEstimateSequenceRangeRule(255, 86400);
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
