package com.acme.finance.cashmgmt.sweep.target;

public record PercentGlobalSweepBundleAdjuster(double percent) implements GlobalSweepBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalSweepBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
