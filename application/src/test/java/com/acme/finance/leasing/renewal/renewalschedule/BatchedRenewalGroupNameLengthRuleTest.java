package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedRenewalGroupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BatchedRenewalGroupNameLengthRule rule = new BatchedRenewalGroupNameLengthRule(64);
        BatchedRenewalGroup item = BatchedRenewalGroups.newBatchedRenewalGroup("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
