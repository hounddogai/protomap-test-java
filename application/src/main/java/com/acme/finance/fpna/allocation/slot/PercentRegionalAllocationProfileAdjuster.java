package com.acme.finance.fpna.allocation.slot;

public record PercentRegionalAllocationProfileAdjuster(double percent) implements RegionalAllocationProfileFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalAllocationProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
