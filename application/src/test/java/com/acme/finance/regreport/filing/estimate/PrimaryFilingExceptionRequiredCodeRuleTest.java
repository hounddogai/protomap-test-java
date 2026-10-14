package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryFilingExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryFilingExceptionRequiredCodeRule rule = new PrimaryFilingExceptionRequiredCodeRule("primary filing exception needs a value");
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
