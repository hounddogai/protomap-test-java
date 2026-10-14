package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalExposureMappingNameLengthRuleTest {
    @Test
    void flagsALongName() {
        GlobalExposureMappingNameLengthRule rule = new GlobalExposureMappingNameLengthRule(255);
        GlobalExposureMapping item = GlobalExposureMappings.newGlobalExposureMapping("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
