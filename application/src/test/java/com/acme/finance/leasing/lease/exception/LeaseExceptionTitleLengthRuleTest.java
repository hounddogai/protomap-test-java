package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseExceptionTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LeaseExceptionTitleLengthRule rule = new LeaseExceptionTitleLengthRule(86400);
        LeaseException item = LeaseExceptions.newLeaseException("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
