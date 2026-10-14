package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCommitmentLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements CommitmentLedgerStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CommitmentLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
