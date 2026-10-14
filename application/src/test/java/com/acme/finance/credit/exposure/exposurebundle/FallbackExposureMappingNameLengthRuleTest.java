package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackExposureMappingNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FallbackExposureMappingNameLengthRule rule = new FallbackExposureMappingNameLengthRule(120);
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
