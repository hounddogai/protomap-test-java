package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class WeightedApprovalChainSnapshotRules {
    private WeightedApprovalChainSnapshotRules() {}

    public static WeightedApprovalChainSnapshotValidator defaultWeightedApprovalChainSnapshotValidator() {
        return new WeightedApprovalChainSnapshotValidator(
                new ArrayList<>(List.of(
                        new WeightedApprovalChainSnapshotReviewerLengthRule(3600),
                        new WeightedApprovalChainSnapshotRequiredNameRule("weighted approval chain snapshot needs a value"),
                        new WeightedApprovalChainSnapshotCodeLengthRule(64),
                        new WeightedApprovalChainSnapshotRequiredReviewerRule("weighted approval chain snapshot needs a value"),
                        new WeightedApprovalChainSnapshotNameLengthRule(32),
                        new WeightedApprovalChainSnapshotCreatedAtRangeRule(3600, 86400))));
    }
}
