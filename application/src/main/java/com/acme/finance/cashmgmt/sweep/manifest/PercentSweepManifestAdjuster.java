package com.acme.finance.cashmgmt.sweep.manifest;

public record PercentSweepManifestAdjuster(double percent) implements SweepManifestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
