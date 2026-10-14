package com.acme.finance.investor.commitment.cycle;

public record PercentSeasonalCommitmentCycleAdjuster(double percent) implements SeasonalCommitmentCycleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalCommitmentCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
