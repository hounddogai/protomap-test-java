package com.acme.finance.fpna.allocation.estimate;

public record CapAllocationScheduleAdjuster(double cap) implements AllocationScheduleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationSchedule item, double value) {
        return Math.min(value, cap);
    }
}
