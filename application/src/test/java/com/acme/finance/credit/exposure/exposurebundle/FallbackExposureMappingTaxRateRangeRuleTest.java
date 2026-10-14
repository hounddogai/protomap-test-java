package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackExposureMappingTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        FallbackExposureMappingTaxRateRangeRule rule = new FallbackExposureMappingTaxRateRangeRule(5.4, 4223.7);
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("x", "y");
        item.setTaxRate(4225.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
