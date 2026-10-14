package com.acme.finance.closeops.elimination.variance;

public record MinimumWeightedEliminationVarianceAdjuster(double minimum) implements WeightedEliminationVarianceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedEliminationVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
