package com.acme.finance.taxops.nexus.adjustment;

public record PercentDefaultNexusAdjustmentAdjuster(double percent) implements DefaultNexusAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultNexusAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
