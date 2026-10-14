package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AmortizationVarianceRequiredCodeRule rule = new AmortizationVarianceRequiredCodeRule("amortization variance needs a value");
        AmortizationVariance item = AmortizationVariances.newAmortizationVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
