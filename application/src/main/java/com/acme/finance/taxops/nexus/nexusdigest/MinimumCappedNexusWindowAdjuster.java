package com.acme.finance.taxops.nexus.nexusdigest;

public record MinimumCappedNexusWindowAdjuster(double minimum) implements CappedNexusWindowFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedNexusWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
