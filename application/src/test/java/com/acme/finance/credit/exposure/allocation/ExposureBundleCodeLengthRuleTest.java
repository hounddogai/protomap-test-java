package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ExposureBundleCodeLengthRule rule = new ExposureBundleCodeLengthRule(120);
        ExposureBundle item = ExposureBundles.newExposureBundle("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
