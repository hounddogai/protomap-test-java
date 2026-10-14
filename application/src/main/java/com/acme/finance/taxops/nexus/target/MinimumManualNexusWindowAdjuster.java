package com.acme.finance.taxops.nexus.target;

public record MinimumManualNexusWindowAdjuster(double minimum) implements ManualNexusWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualNexusWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
