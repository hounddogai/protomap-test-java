package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedVarianceBundleRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        WeightedVarianceBundleRequiredCurrencyRule rule = new WeightedVarianceBundleRequiredCurrencyRule("weighted variance bundle needs a value");
        WeightedVarianceBundle item = WeightedVarianceBundles.newWeightedVarianceBundle("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
