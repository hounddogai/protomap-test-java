package com.acme.finance.investor.distribution.mapping;

public record MinimumDistributionMappingAdjuster(double minimum) implements DistributionMappingModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
