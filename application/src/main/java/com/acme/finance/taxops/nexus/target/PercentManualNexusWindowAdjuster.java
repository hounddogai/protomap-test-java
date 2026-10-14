package com.acme.finance.taxops.nexus.target;

public record PercentManualNexusWindowAdjuster(double percent) implements ManualNexusWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualNexusWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
