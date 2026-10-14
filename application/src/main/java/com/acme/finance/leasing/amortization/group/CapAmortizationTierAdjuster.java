package com.acme.finance.leasing.amortization.group;

public record CapAmortizationTierAdjuster(double cap) implements AmortizationTierFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationTier item, double value) {
        return Math.min(value, cap);
    }
}
