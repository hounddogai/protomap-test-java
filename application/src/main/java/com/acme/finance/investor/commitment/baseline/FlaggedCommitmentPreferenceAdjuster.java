package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCommitmentPreferenceAdjuster(
        Registry flags,
        String flag,
        double percent) implements CommitmentPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CommitmentPreference item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
