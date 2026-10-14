package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureOverrideDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ExposureOverrideDiscountRangeRule rule = new ExposureOverrideDiscountRangeRule(6.8, 4027.5);
        ExposureOverride item = ExposureOverrides.newExposureOverride("x", "y");
        item.setDiscount(4029.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
