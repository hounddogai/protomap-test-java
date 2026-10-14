package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLeasePolicyRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        BatchedLeasePolicyRequiredDescriptionRule rule = new BatchedLeasePolicyRequiredDescriptionRule("batched lease policy needs a value");
        BatchedLeasePolicy item = BatchedLeasePolicies.newBatchedLeasePolicy("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
