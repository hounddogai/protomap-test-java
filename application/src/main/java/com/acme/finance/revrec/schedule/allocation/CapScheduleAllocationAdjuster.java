package com.acme.finance.revrec.schedule.allocation;

public record CapScheduleAllocationAdjuster(double cap) implements ScheduleAllocationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleAllocation item, double value) {
        return Math.min(value, cap);
    }
}
