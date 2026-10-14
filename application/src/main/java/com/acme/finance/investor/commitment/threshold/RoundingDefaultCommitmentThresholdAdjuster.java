package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultCommitmentThresholdAdjuster(double step) implements DefaultCommitmentThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultCommitmentThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
