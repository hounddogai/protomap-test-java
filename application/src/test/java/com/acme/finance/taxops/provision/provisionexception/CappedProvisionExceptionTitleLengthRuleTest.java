package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedProvisionExceptionTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CappedProvisionExceptionTitleLengthRule rule = new CappedProvisionExceptionTitleLengthRule(80);
        CappedProvisionException item = CappedProvisionExceptions.newCappedProvisionException("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
