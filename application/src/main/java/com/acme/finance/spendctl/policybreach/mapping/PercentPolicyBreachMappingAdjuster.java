package com.acme.finance.spendctl.policybreach.mapping;

public record PercentPolicyBreachMappingAdjuster(double percent) implements PolicyBreachMappingFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
