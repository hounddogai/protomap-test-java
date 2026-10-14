package com.acme.finance.leasing.amortization.policy;

public record CapLegacyAmortizationPolicyAdjuster(double cap) implements LegacyAmortizationPolicyFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyAmortizationPolicy item, double value) {
        return Math.min(value, cap);
    }
}
