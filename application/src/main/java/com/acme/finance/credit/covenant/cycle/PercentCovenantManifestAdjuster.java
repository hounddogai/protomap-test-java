package com.acme.finance.credit.covenant.cycle;

public record PercentCovenantManifestAdjuster(double percent) implements CovenantManifestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
