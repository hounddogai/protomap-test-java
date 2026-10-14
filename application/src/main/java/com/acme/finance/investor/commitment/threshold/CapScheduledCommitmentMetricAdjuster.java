package com.acme.finance.investor.commitment.threshold;

public record CapScheduledCommitmentMetricAdjuster(double cap) implements ScheduledCommitmentMetricAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledCommitmentMetric item, double value) {
        return Math.min(value, cap);
    }
}
