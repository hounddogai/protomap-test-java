package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ExposureExceptionRequiredCodeRule rule = new ExposureExceptionRequiredCodeRule("exposure exception needs an entry");
        ExposureException item = ExposureExceptions.newExposureException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
