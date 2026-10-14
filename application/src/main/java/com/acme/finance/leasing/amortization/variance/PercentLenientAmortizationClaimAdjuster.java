package com.acme.finance.leasing.amortization.variance;

public record PercentLenientAmortizationClaimAdjuster(double percent) implements LenientAmortizationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientAmortizationClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
