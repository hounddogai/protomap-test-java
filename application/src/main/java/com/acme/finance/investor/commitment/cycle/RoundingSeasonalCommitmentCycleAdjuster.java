package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalCommitmentCycleAdjuster(double step) implements SeasonalCommitmentCycleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalCommitmentCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
