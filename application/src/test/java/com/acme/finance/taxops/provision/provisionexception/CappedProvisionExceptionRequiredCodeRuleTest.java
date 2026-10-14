package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedProvisionExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedProvisionExceptionRequiredCodeRule rule = new CappedProvisionExceptionRequiredCodeRule("capped provision exception needs a value");
        CappedProvisionException item = CappedProvisionExceptions.newCappedProvisionException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
