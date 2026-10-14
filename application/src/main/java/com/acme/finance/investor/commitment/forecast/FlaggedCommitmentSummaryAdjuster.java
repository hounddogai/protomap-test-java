package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCommitmentSummaryAdjuster(
        Registry flags,
        String flag,
        double percent) implements CommitmentSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CommitmentSummary item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
