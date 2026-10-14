package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentSnapshotRules {
    private CommitmentSnapshotRules() {}

    public static CommitmentSnapshotValidator defaultCommitmentSnapshotValidator() {
        return new CommitmentSnapshotValidator(
                new ArrayList<>(List.of(
                        new CommitmentSnapshotRequiredCategoryRule("commitment snapshot needs this field"),
                        new CommitmentSnapshotAllowedCategoryRule(new ArrayList<>()),
                        new CommitmentSnapshotApprovedGuardRule(86400),
                        new CommitmentSnapshotCodePrefixRule("Q"),
                        new CommitmentSnapshotWeightRangeRule(0.9, 3208.2),
                        new CommitmentSnapshotTitleLengthRule(255))));
    }
}
