package com.acme.finance.investor.commitment.allocation;

public record MinimumLegacyCommitmentBaselineAdjuster(double minimum) implements LegacyCommitmentBaselineModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyCommitmentBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
