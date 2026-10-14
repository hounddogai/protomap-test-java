package com.acme.finance.spendctl.policybreach.mapping;

public record CapPolicyBreachMappingAdjuster(double cap) implements PolicyBreachMappingFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachMapping item, double value) {
        return Math.min(value, cap);
    }
}
