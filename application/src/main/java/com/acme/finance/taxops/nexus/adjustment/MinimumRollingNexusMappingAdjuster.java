package com.acme.finance.taxops.nexus.adjustment;

public record MinimumRollingNexusMappingAdjuster(double minimum) implements RollingNexusMappingFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingNexusMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
