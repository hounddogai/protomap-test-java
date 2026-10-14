package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCommitmentSnapshotRules {
    private ScheduledCommitmentSnapshotRules() {}

    public static ScheduledCommitmentSnapshotValidator defaultScheduledCommitmentSnapshotValidator() {
        return new ScheduledCommitmentSnapshotValidator(
                new ArrayList<>(List.of(
                        new ScheduledCommitmentSnapshotRequiredFiscalPeriodRule("scheduled commitment snapshot needs a value"),
                        new ScheduledCommitmentSnapshotFiscalPeriodLengthRule(255),
                        new ScheduledCommitmentSnapshotApprovedGuardRule(32),
                        new ScheduledCommitmentSnapshotRequiredCodeRule("scheduled commitment snapshot needs a value"),
                        new ScheduledCommitmentSnapshotRequiredTitleRule("scheduled commitment snapshot needs this field"),
                        new ScheduledCommitmentSnapshotCodeLengthRule(80))));
    }
}
