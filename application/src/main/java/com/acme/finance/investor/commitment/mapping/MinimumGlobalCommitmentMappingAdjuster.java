package com.acme.finance.investor.commitment.mapping;

public record MinimumGlobalCommitmentMappingAdjuster(double minimum) implements GlobalCommitmentMappingStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalCommitmentMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
