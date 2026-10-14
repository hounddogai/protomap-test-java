package com.acme.finance.taxops.nexus.adjustment;

public record PercentRollingNexusMappingAdjuster(double percent) implements RollingNexusMappingFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingNexusMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
