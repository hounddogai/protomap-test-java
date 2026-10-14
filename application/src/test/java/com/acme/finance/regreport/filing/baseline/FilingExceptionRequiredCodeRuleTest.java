package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingExceptionRequiredCodeRule rule = new FilingExceptionRequiredCodeRule("filing exception needs a value");
        FilingException item = FilingExceptions.newFilingException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
