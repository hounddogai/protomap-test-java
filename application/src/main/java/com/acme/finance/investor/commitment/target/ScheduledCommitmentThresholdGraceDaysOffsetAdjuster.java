package com.acme.finance.investor.commitment.target;

public record ScheduledCommitmentThresholdGraceDaysOffsetAdjuster(
        double weight) implements ScheduledCommitmentThresholdFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(ScheduledCommitmentThreshold item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
