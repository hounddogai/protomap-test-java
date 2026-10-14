package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationAdjustmentTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        AmortizationAdjustmentTaxRateRangeRule rule = new AmortizationAdjustmentTaxRateRangeRule(7.9, 867.7);
        AmortizationAdjustment item = AmortizationAdjustments.newAmortizationAdjustment("x", "y");
        item.setTaxRate(869.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
