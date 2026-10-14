package com.acme.finance.investor.commitment.proposal;

public record PercentPendingCommitmentWindowAdjuster(double percent) implements PendingCommitmentWindowStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingCommitmentWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
