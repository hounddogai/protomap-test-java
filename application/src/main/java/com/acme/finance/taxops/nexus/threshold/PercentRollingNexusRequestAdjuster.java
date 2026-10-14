package com.acme.finance.taxops.nexus.threshold;

public record PercentRollingNexusRequestAdjuster(double percent) implements RollingNexusRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingNexusRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
