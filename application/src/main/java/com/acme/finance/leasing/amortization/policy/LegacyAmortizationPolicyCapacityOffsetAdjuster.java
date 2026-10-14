package com.acme.finance.leasing.amortization.policy;

public record LegacyAmortizationPolicyCapacityOffsetAdjuster(double weight) implements LegacyAmortizationPolicyFactor {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(LegacyAmortizationPolicy item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
