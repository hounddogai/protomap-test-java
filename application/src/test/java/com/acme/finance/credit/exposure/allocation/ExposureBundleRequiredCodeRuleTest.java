package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ExposureBundleRequiredCodeRule rule = new ExposureBundleRequiredCodeRule("exposure bundle needs a value");
        ExposureBundle item = ExposureBundles.newExposureBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
