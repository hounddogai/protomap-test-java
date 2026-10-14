package com.acme.finance.investor.commitment.cycle;

public record MinimumSeasonalCommitmentCycleAdjuster(double minimum) implements SeasonalCommitmentCycleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalCommitmentCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
