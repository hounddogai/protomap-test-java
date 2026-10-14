package com.acme.finance.investor.commitment.allocation;

public record PercentLegacyCommitmentBaselineAdjuster(double percent) implements LegacyCommitmentBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyCommitmentBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
