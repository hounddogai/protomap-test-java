package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredExposureBundleRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        TieredExposureBundleRequiredCategoryRule rule = new TieredExposureBundleRequiredCategoryRule("tiered exposure bundle needs this field");
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
