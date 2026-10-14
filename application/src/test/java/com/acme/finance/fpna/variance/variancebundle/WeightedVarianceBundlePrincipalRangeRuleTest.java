package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedVarianceBundlePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        WeightedVarianceBundlePrincipalRangeRule rule = new WeightedVarianceBundlePrincipalRangeRule(1.4, 2646.2);
        WeightedVarianceBundle item = WeightedVarianceBundles.newWeightedVarianceBundle("x", "y");
        item.setPrincipal(2647.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
