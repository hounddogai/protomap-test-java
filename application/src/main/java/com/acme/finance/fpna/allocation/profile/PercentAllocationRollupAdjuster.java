package com.acme.finance.fpna.allocation.profile;

public record PercentAllocationRollupAdjuster(double percent) implements AllocationRollupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
