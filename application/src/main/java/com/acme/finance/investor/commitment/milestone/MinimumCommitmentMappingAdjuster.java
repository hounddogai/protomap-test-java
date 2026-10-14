package com.acme.finance.investor.commitment.milestone;

public record MinimumCommitmentMappingAdjuster(double minimum) implements CommitmentMappingModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CommitmentMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
