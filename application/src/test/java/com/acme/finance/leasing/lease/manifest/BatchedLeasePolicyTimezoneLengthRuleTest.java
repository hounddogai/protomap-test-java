package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLeasePolicyTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        BatchedLeasePolicyTimezoneLengthRule rule = new BatchedLeasePolicyTimezoneLengthRule(80);
        BatchedLeasePolicy item = BatchedLeasePolicies.newBatchedLeasePolicy("x", "y");
        item.setTimezone("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
