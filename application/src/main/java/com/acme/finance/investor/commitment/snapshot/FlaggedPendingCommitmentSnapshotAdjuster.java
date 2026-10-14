package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingCommitmentSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingCommitmentSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingCommitmentSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
