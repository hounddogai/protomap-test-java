package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedVarianceBundleRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        WeightedVarianceBundleRequiredTimezoneRule rule = new WeightedVarianceBundleRequiredTimezoneRule("weighted variance bundle needs a value");
        WeightedVarianceBundle item = WeightedVarianceBundles.newWeightedVarianceBundle("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
