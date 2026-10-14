package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedApprovalChainSnapshotReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        WeightedApprovalChainSnapshotReviewerLengthRule rule = new WeightedApprovalChainSnapshotReviewerLengthRule(255);
        WeightedApprovalChainSnapshot item = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot("x", "y");
        item.setReviewer("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
