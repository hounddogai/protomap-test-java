package com.acme.finance.fpna.allocation.plan;

public record PercentAllocationSummaryAdjuster(double percent) implements AllocationSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
