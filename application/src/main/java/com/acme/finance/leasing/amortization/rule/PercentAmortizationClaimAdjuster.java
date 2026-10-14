package com.acme.finance.leasing.amortization.rule;

public record PercentAmortizationClaimAdjuster(double percent) implements AmortizationClaimFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
