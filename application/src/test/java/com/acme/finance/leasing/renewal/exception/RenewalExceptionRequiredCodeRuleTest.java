package com.acme.finance.leasing.renewal.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RenewalExceptionRequiredCodeRule rule = new RenewalExceptionRequiredCodeRule("renewal exception needs a value");
        RenewalException item = RenewalExceptions.newRenewalException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
