package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainOverrideCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        BatchedApprovalChainOverrideCapacityRangeRule rule = new BatchedApprovalChainOverrideCapacityRangeRule(1000, 1000);
        BatchedApprovalChainOverride item = BatchedApprovalChainOverrides.newBatchedApprovalChainOverride("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
