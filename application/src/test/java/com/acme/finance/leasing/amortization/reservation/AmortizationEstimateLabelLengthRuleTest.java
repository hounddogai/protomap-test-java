package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationEstimateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AmortizationEstimateLabelLengthRule rule = new AmortizationEstimateLabelLengthRule(255);
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
