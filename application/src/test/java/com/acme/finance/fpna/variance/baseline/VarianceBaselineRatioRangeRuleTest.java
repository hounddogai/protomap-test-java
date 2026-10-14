package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceBaselineRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        VarianceBaselineRatioRangeRule rule = new VarianceBaselineRatioRangeRule(0.2, 746.1);
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("x", "y");
        item.setRatio(747.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
