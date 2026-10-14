package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledCommitmentThresholdAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledCommitmentThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledCommitmentThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
