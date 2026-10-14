package com.acme.finance.investor.allocation.rule;

public record CapDefaultAllocationPolicyAdjuster(double cap) implements DefaultAllocationPolicyFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultAllocationPolicy item, double value) {
        return Math.min(value, cap);
    }
}
