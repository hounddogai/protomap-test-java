package com.acme.finance.fpna.allocation.summary;

public record PercentRollingAllocationSummaryAdjuster(double percent) implements RollingAllocationSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingAllocationSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
