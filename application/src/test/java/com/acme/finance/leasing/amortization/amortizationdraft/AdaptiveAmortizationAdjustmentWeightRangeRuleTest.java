package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveAmortizationAdjustmentWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        AdaptiveAmortizationAdjustmentWeightRangeRule rule = new AdaptiveAmortizationAdjustmentWeightRangeRule(8.0, 2585.3);
        AdaptiveAmortizationAdjustment item = AdaptiveAmortizationAdjustments.newAdaptiveAmortizationAdjustment("x", "y");
        item.setWeight(2586.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
