package com.acme.finance.investor.allocation.rule;

public record PercentAllocationScheduleAdjuster(double percent) implements AllocationScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
