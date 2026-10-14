package com.acme.finance.spendctl.policybreach.forecast;

public record CapPolicyBreachAllocationAdjuster(double cap) implements PolicyBreachAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachAllocation item, double value) {
        return Math.min(value, cap);
    }
}
