package com.acme.finance.investor.commitment.target;

public record CapScheduledCommitmentThresholdAdjuster(double cap) implements ScheduledCommitmentThresholdFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledCommitmentThreshold item, double value) {
        return Math.min(value, cap);
    }
}
