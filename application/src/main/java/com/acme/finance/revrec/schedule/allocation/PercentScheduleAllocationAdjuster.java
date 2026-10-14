package com.acme.finance.revrec.schedule.allocation;

public record PercentScheduleAllocationAdjuster(double percent) implements ScheduleAllocationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
