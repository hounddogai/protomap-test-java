package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceBaselineExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        VarianceBaselineExposureRangeRule rule = new VarianceBaselineExposureRangeRule(2.4, 1316.6);
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("x", "y");
        item.setExposure(1318.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
