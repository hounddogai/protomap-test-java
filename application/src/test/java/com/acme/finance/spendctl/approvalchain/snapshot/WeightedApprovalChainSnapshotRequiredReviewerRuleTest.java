package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedApprovalChainSnapshotRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        WeightedApprovalChainSnapshotRequiredReviewerRule rule = new WeightedApprovalChainSnapshotRequiredReviewerRule("weighted approval chain snapshot needs an entry");
        WeightedApprovalChainSnapshot item = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
