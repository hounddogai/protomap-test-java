package com.acme.finance.taxops.nexus.recorditem;

public record PercentDefaultNexusBatchAdjuster(double percent) implements DefaultNexusBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultNexusBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
