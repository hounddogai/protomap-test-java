package com.acme.finance.taxops.nexus.threshold;

public record MinimumTieredNexusProfileAdjuster(double minimum) implements TieredNexusProfileModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredNexusProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
