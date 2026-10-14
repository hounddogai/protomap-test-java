package com.acme.finance.credit.exposure.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureMappingLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        ExposureMappingLocaleLengthRule rule = new ExposureMappingLocaleLengthRule(64);
        ExposureMapping item = ExposureMappings.newExposureMapping("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
