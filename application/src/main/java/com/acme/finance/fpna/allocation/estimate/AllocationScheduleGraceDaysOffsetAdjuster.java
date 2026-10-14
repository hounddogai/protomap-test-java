package com.acme.finance.fpna.allocation.estimate;

public record AllocationScheduleGraceDaysOffsetAdjuster(double weight) implements AllocationScheduleFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(AllocationSchedule item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
