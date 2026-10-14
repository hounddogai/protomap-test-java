package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledCommitmentThresholdAdjuster(double step) implements ScheduledCommitmentThresholdFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledCommitmentThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
