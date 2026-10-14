package com.acme.finance.leasing.amortization.policy;

public record PercentTieredAmortizationClaimAdjuster(double percent) implements TieredAmortizationClaimModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredAmortizationClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
