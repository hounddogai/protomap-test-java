package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureProfileFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ExposureProfileFxRateRangeRule rule = new ExposureProfileFxRateRangeRule(9.4, 1590.7);
        ExposureProfile item = ExposureProfiles.newExposureProfile("x", "y");
        item.setFxRate(1592.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
