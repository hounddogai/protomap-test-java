package com.acme.finance.taxops.nexus.overrideitem;

public record MinimumBatchedNexusProfileAdjuster(double minimum) implements BatchedNexusProfileAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedNexusProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
