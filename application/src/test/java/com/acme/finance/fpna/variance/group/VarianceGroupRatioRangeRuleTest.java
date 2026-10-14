package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceGroupRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        VarianceGroupRatioRangeRule rule = new VarianceGroupRatioRangeRule(8.4, 2546.6);
        VarianceGroup item = VarianceGroups.newVarianceGroup("x", "y");
        item.setRatio(2548.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
