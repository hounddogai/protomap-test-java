package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureExceptionChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        ExposureExceptionChannelLengthRule rule = new ExposureExceptionChannelLengthRule(64);
        ExposureException item = ExposureExceptions.newExposureException("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
