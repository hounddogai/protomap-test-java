package com.acme.finance.leasing.amortization.policy;

public record PercentLegacyAmortizationPolicyAdjuster(double percent) implements LegacyAmortizationPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyAmortizationPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
