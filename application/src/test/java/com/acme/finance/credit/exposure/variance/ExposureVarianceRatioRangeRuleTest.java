package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureVarianceRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ExposureVarianceRatioRangeRule rule = new ExposureVarianceRatioRangeRule(0.5, 1624.5);
        ExposureVariance item = ExposureVariances.newExposureVariance("x", "y");
        item.setRatio(1626.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
