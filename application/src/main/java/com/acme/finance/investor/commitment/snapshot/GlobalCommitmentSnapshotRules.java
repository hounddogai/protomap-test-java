package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCommitmentSnapshotRules {
    private GlobalCommitmentSnapshotRules() {}

    public static GlobalCommitmentSnapshotValidator defaultGlobalCommitmentSnapshotValidator() {
        return new GlobalCommitmentSnapshotValidator(
                new ArrayList<>(List.of(
                        new GlobalCommitmentSnapshotAllowedCodeRule(new ArrayList<>()),
                        new GlobalCommitmentSnapshotRequiredCodeRule("global commitment snapshot needs a value"),
                        new GlobalCommitmentSnapshotRequiredLabelRule("global commitment snapshot needs an entry"),
                        new GlobalCommitmentSnapshotGlAccountLengthRule(1000))));
    }
}
