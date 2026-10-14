package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackExposureMappingMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        FallbackExposureMappingMarginRangeRule rule = new FallbackExposureMappingMarginRangeRule(4.0, 3467.8);
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("x", "y");
        item.setMargin(3469.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
