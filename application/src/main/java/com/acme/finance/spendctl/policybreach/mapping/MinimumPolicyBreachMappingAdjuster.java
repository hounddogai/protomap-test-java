package com.acme.finance.spendctl.policybreach.mapping;

public record MinimumPolicyBreachMappingAdjuster(double minimum) implements PolicyBreachMappingFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
