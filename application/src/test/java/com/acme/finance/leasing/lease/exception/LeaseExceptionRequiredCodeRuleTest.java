package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LeaseExceptionRequiredCodeRule rule = new LeaseExceptionRequiredCodeRule("lease exception needs a value");
        LeaseException item = LeaseExceptions.newLeaseException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
