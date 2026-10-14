package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedProvisionExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedProvisionExceptionCodeLengthRule rule = new CappedProvisionExceptionCodeLengthRule(16);
        CappedProvisionException item = CappedProvisionExceptions.newCappedProvisionException("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
