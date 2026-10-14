package com.acme.finance.taxops.nexus.threshold;

public record MinimumRollingNexusRequestAdjuster(double minimum) implements RollingNexusRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingNexusRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
