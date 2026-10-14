package com.acme.finance.investor.allocation.adjustment;

public record PercentAllocationDigestAdjuster(double percent) implements AllocationDigestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
