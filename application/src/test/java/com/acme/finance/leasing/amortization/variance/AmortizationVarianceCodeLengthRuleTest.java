package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AmortizationVarianceCodeLengthRule rule = new AmortizationVarianceCodeLengthRule(3600);
        AmortizationVariance item = AmortizationVariances.newAmortizationVariance("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
