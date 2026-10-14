package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationVarianceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AmortizationVarianceNameLengthRule rule = new AmortizationVarianceNameLengthRule(64);
        AmortizationVariance item = AmortizationVariances.newAmortizationVariance("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
