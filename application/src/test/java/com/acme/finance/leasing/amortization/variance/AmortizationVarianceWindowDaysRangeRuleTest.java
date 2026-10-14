package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationVarianceWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        AmortizationVarianceWindowDaysRangeRule rule = new AmortizationVarianceWindowDaysRangeRule(32, 255);
        AmortizationVariance item = AmortizationVariances.newAmortizationVariance("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
