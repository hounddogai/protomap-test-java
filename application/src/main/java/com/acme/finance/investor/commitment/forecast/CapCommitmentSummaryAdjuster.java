package com.acme.finance.investor.commitment.forecast;

public record CapCommitmentSummaryAdjuster(double cap) implements CommitmentSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CommitmentSummary item, double value) {
        return Math.min(value, cap);
    }
}
