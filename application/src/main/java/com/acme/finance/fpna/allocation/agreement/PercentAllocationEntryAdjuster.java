package com.acme.finance.fpna.allocation.agreement;

public record PercentAllocationEntryAdjuster(double percent) implements AllocationEntryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
