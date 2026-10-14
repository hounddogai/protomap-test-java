package com.acme.finance.fpna.allocation.summary;

public record CapSeasonalAllocationPolicyAdjuster(double cap) implements SeasonalAllocationPolicyFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalAllocationPolicy item, double value) {
        return Math.min(value, cap);
    }
}
