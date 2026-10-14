package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalExposureMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalExposureMappingRequiredCodeRule rule = new GlobalExposureMappingRequiredCodeRule("global exposure mapping needs an entry");
        GlobalExposureMapping item = GlobalExposureMappings.newGlobalExposureMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
