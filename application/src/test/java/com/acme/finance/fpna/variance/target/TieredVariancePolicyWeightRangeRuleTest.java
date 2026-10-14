package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredVariancePolicyWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        TieredVariancePolicyWeightRangeRule rule = new TieredVariancePolicyWeightRangeRule(3.2, 1732.5);
        TieredVariancePolicy item = TieredVariancePolicies.newTieredVariancePolicy("x", "y");
        item.setWeight(1734.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
