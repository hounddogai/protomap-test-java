package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackExposureMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackExposureMappingRequiredLabelRule rule = new FallbackExposureMappingRequiredLabelRule("fallback exposure mapping needs this field");
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
