package com.acme.finance.spendctl.policybreach.forecast;

public record PercentPolicyBreachAllocationAdjuster(double percent) implements PolicyBreachAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
