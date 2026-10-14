package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackExposureMappingRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FallbackExposureMappingRequiredNameRule rule = new FallbackExposureMappingRequiredNameRule("fallback exposure mapping needs a value");
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
