package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedVarianceBundleCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        WeightedVarianceBundleCeilingRangeRule rule = new WeightedVarianceBundleCeilingRangeRule(6.5, 568.8);
        WeightedVarianceBundle item = WeightedVarianceBundles.newWeightedVarianceBundle("x", "y");
        item.setCeiling(570.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
