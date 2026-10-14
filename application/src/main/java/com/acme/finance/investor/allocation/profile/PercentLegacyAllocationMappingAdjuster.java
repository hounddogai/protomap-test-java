package com.acme.finance.investor.allocation.profile;

public record PercentLegacyAllocationMappingAdjuster(double percent) implements LegacyAllocationMappingFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyAllocationMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
