package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureOverrideCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        ExposureOverrideCountryLengthRule rule = new ExposureOverrideCountryLengthRule(80);
        ExposureOverride item = ExposureOverrides.newExposureOverride("x", "y");
        item.setCountry("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
