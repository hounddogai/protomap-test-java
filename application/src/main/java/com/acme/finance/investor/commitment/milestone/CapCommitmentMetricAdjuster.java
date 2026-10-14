package com.acme.finance.investor.commitment.milestone;

public record CapCommitmentMetricAdjuster(double cap) implements CommitmentMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CommitmentMetric item, double value) {
        return Math.min(value, cap);
    }
}
