package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public record WeightedApprovalChainSnapshotRequiredReviewerRule(
        String message) implements WeightedApprovalChainSnapshotRule {
    @Override
    public List<String> check(WeightedApprovalChainSnapshot item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
