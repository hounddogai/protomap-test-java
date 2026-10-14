package com.acme.finance.investor.allocation.rule;

public record AllocationScheduleSequenceOffsetAdjuster(double weight) implements AllocationScheduleFactor {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(AllocationSchedule item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
