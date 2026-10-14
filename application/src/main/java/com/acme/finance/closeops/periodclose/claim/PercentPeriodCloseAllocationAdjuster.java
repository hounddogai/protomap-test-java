package com.acme.finance.closeops.periodclose.claim;

public record PercentPeriodCloseAllocationAdjuster(double percent) implements PeriodCloseAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
