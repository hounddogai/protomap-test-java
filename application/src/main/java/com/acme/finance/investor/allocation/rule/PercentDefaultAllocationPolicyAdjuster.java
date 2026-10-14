package com.acme.finance.investor.allocation.rule;

public record PercentDefaultAllocationPolicyAdjuster(double percent) implements DefaultAllocationPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultAllocationPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
