package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureExceptionRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ExposureExceptionRequiredTitleRule rule = new ExposureExceptionRequiredTitleRule("exposure exception needs an entry");
        ExposureException item = ExposureExceptions.newExposureException("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
