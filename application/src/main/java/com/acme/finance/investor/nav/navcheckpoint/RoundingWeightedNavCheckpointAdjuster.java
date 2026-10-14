package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedNavCheckpointAdjuster(double step) implements WeightedNavCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedNavCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
