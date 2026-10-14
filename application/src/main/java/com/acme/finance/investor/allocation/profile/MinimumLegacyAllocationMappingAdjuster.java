package com.acme.finance.investor.allocation.profile;

public record MinimumLegacyAllocationMappingAdjuster(double minimum) implements LegacyAllocationMappingFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyAllocationMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
