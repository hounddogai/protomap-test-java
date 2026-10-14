package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationVarianceTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        AmortizationVarianceTimezoneLengthRule rule = new AmortizationVarianceTimezoneLengthRule(32);
        AmortizationVariance item = AmortizationVariances.newAmortizationVariance("x", "y");
        item.setTimezone("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
