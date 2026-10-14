package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureExceptionRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        ExposureExceptionRequiredChannelRule rule = new ExposureExceptionRequiredChannelRule("exposure exception needs this field");
        ExposureException item = ExposureExceptions.newExposureException("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
