package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLeasePolicyBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        PendingLeasePolicyBatchSizeRangeRule rule = new PendingLeasePolicyBatchSizeRangeRule(64, 1000);
        PendingLeasePolicy item = PendingLeasePolicies.newPendingLeasePolicy("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
