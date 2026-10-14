package com.acme.finance.investor.commitment.cycle;

public record CapSeasonalCommitmentCycleAdjuster(double cap) implements SeasonalCommitmentCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalCommitmentCycle item, double value) {
        return Math.min(value, cap);
    }
}
