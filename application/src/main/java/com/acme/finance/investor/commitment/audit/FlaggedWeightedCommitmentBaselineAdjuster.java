package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedCommitmentBaselineAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedCommitmentBaselineStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedCommitmentBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
