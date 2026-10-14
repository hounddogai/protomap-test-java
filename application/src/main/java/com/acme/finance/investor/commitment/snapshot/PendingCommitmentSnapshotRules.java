package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class PendingCommitmentSnapshotRules {
    private PendingCommitmentSnapshotRules() {}

    public static PendingCommitmentSnapshotValidator defaultPendingCommitmentSnapshotValidator() {
        return new PendingCommitmentSnapshotValidator(
                new ArrayList<>(List.of(
                        new PendingCommitmentSnapshotRequiredRegionRule("pending commitment snapshot needs a value"),
                        new PendingCommitmentSnapshotRequiredCodeRule("pending commitment snapshot needs a value"),
                        new PendingCommitmentSnapshotCodePrefixRule("OPS"),
                        new PendingCommitmentSnapshotFiscalPeriodLengthRule(1000),
                        new PendingCommitmentSnapshotPriorityRangeRule(16, 255))));
    }
}
