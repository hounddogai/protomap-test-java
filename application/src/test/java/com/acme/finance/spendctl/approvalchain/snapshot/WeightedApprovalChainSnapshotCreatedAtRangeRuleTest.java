package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedApprovalChainSnapshotCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        WeightedApprovalChainSnapshotCreatedAtRangeRule rule = new WeightedApprovalChainSnapshotCreatedAtRangeRule(16, 32);
        WeightedApprovalChainSnapshot item = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot("x", "y");
        item.setCreatedAt(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
