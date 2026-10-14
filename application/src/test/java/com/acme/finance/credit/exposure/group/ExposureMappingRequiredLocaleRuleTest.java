package com.acme.finance.credit.exposure.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureMappingRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        ExposureMappingRequiredLocaleRule rule = new ExposureMappingRequiredLocaleRule("exposure mapping needs this field");
        ExposureMapping item = ExposureMappings.newExposureMapping("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
