package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationEstimateAdjuster(double step) implements EliminationEstimateStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
