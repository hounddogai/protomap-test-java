package com.acme.finance.investor.allocation.profile;

public record CapLegacyAllocationMappingAdjuster(double cap) implements LegacyAllocationMappingFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyAllocationMapping item, double value) {
        return Math.min(value, cap);
    }
}
