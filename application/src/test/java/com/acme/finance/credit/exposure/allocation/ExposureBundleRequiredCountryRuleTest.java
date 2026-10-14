package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureBundleRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        ExposureBundleRequiredCountryRule rule = new ExposureBundleRequiredCountryRule("exposure bundle needs this field");
        ExposureBundle item = ExposureBundles.newExposureBundle("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
