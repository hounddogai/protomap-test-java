package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLeasePolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedLeasePolicyRequiredCodeRule rule = new BatchedLeasePolicyRequiredCodeRule("batched lease policy needs a value");
        BatchedLeasePolicy item = BatchedLeasePolicies.newBatchedLeasePolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
