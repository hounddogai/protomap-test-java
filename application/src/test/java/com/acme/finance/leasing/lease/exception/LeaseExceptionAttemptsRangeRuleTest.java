package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseExceptionAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        LeaseExceptionAttemptsRangeRule rule = new LeaseExceptionAttemptsRangeRule(64, 120);
        LeaseException item = LeaseExceptions.newLeaseException("x", "y");
        item.setAttempts(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
