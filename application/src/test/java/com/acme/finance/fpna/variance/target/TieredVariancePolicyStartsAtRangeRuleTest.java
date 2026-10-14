package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredVariancePolicyStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        TieredVariancePolicyStartsAtRangeRule rule = new TieredVariancePolicyStartsAtRangeRule(80, 120);
        TieredVariancePolicy item = TieredVariancePolicies.newTieredVariancePolicy("x", "y");
        item.setStartsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
