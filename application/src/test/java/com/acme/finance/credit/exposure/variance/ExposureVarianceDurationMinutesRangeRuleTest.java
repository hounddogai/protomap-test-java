package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureVarianceDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        ExposureVarianceDurationMinutesRangeRule rule = new ExposureVarianceDurationMinutesRangeRule(80, 3600);
        ExposureVariance item = ExposureVariances.newExposureVariance("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
