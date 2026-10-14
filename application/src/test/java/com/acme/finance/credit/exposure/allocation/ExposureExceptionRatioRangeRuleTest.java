package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureExceptionRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ExposureExceptionRatioRangeRule rule = new ExposureExceptionRatioRangeRule(9.8, 2762.6);
        ExposureException item = ExposureExceptions.newExposureException("x", "y");
        item.setRatio(2764.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
