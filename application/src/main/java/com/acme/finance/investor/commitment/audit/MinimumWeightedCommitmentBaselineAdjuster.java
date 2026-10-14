package com.acme.finance.investor.commitment.audit;

public record MinimumWeightedCommitmentBaselineAdjuster(double minimum) implements WeightedCommitmentBaselineStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedCommitmentBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
