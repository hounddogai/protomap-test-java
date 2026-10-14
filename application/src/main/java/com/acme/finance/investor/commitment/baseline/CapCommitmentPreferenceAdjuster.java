package com.acme.finance.investor.commitment.baseline;

public record CapCommitmentPreferenceAdjuster(double cap) implements CommitmentPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CommitmentPreference item, double value) {
        return Math.min(value, cap);
    }
}
