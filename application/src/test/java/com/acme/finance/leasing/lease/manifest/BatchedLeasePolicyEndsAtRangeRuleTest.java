package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedLeasePolicyEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        BatchedLeasePolicyEndsAtRangeRule rule = new BatchedLeasePolicyEndsAtRangeRule(16, 120);
        BatchedLeasePolicy item = BatchedLeasePolicies.newBatchedLeasePolicy("x", "y");
        item.setEndsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
