package com.acme.finance.investor.commitment.window;

public record PercentCommitmentWindowAdjuster(double percent) implements CommitmentWindowStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CommitmentWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
