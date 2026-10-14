package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackExposureMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackExposureMappingCodeLengthRule rule = new FallbackExposureMappingCodeLengthRule(64);
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
