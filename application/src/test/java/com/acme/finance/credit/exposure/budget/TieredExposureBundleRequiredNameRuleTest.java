package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredExposureBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredExposureBundleRequiredNameRule rule = new TieredExposureBundleRequiredNameRule("tiered exposure bundle needs an entry");
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
